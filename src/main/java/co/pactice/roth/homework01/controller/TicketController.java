package co.pactice.roth.homework01.controller;

import co.pactice.roth.homework01.dto.TicketRequest;
import co.pactice.roth.homework01.model.TicketStatus;
import co.pactice.roth.homework01.model.Ticket;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@RestController
@RequestMapping("api/v1/tickets")
public class TicketController {

    private final List<Ticket> tickets = new ArrayList<>();
    private final AtomicInteger atomicInteger = new AtomicInteger(6);

    public TicketController() {
        tickets.add(new Ticket(1, "Max Verstappen", "2026-03-01", "PP",
                "SR", 10, true, TicketStatus.BOOKED, "A01"));
        tickets.add(new Ticket(2, "Gwen Stacy", "2026-03-10", "KP",
                "KPS", 12, true, TicketStatus.CANCELLED, "A02"));
        tickets.add(new Ticket(3, "Bruce Wayne", "2026-03-08", "SR",
                "PVH", 9, false, TicketStatus.COMPLETED, "A04"));
        tickets.add(new Ticket(4, "Linus Torvald", "2026-02-02", "KPC",
                "KPS", 16, true, TicketStatus.COMPLETED, "D-12"));
        tickets.add(new Ticket(5, "Mariko", "2026-03-01", "PP",
                "PVH", 15, false, TicketStatus.BOOKED, "F-15"));
    }

    // get all tickets
    @GetMapping
    public ResponseEntity<List<Ticket>> getAllTickets(@RequestParam(defaultValue = "1") int page,
                                                      @RequestParam(defaultValue = "5") int size) {
        if (page < 1 || size < 1) {
            return ResponseEntity.badRequest().build();
        }
        int startIndex = (page - 1) * size;

        if (startIndex >= tickets.size()) {
            return ResponseEntity.ok(new ArrayList<>());
        }

        int endIndex = Math.min(startIndex + size, tickets.size());
        List<Ticket> paginatedTickets = tickets.subList(startIndex, endIndex);
        return ResponseEntity.ok(paginatedTickets);
    }

    // get a ticket by id
    @GetMapping("/{id}")
    public ResponseEntity<Ticket> getTicketById(@PathVariable int id) {
        for (Ticket ticket : tickets) {
            if (ticket.getTicketId() == id) {
                return ResponseEntity.ok(ticket);
            }
        }
        return ResponseEntity.notFound().build();
    }

    // search ticket by passenger name
    @GetMapping("/search")
    public ResponseEntity<List<Ticket>> searchByPassengerName(@RequestParam String name) {

        List<Ticket> ticketList = new ArrayList<>();

        for (Ticket ticket : tickets) {
            if (ticket.getPassengerName().toLowerCase().contains(name.toLowerCase())) {
                ticketList.add(ticket);
            }
        }
        return ResponseEntity.ok(ticketList);
    }

    // filter ticket by status and travel date
    @GetMapping("/filter")
    public ResponseEntity<List<Ticket>> filterTickets(@RequestParam TicketStatus status,
                                                      @RequestParam String travelDate) {
        List<Ticket> result = new ArrayList<>();
        for (Ticket ticket : tickets) {
            if (ticket.getTicketStatus() == status && ticket.getTravelDate().equals(travelDate)) {
                result.add(ticket);
            }
        }
        return ResponseEntity.ok(result);
    }


    // create a ticket
    @PostMapping
    public ResponseEntity<Ticket> createTicket(@RequestBody TicketRequest ticketRequest) {

        Ticket ticket = new Ticket();

        ticket.setTicketId(atomicInteger.getAndIncrement());
        ticket.setPassengerName(ticketRequest.getPassengerName());
        ticket.setSourceStation(ticketRequest.getSourceStation());
        ticket.setDestinationStation(ticketRequest.getDestinationStation());
        ticket.setPrice(ticketRequest.getPrice());
        ticket.setPaymentStatus(ticketRequest.isPaymentStatus());
        ticket.setTicketStatus(ticketRequest.getTicketStatus());
        ticket.setSeatNumber(ticketRequest.getSeatNumber());

        tickets.add(ticket);
        return ResponseEntity.ok(ticket);
    }


    // update a ticket by id
    @PutMapping("/{id}")
    public ResponseEntity<Ticket> updateTicketById(@PathVariable int id,
                                                   @RequestBody TicketRequest ticketRequest) {
        for (Ticket ticket : tickets) {
            if (ticket.getTicketId() == id) {
                ticket.setPassengerName(ticketRequest.getPassengerName());
                ticket.setTravelDate(ticketRequest.getTravelDate());
                ticket.setSourceStation(ticketRequest.getSourceStation());
                ticket.setDestinationStation(ticketRequest.getDestinationStation());
                ticket.setPrice(ticketRequest.getPrice());
                ticket.setTicketStatus(ticketRequest.getTicketStatus());
                ticket.setSeatNumber(ticketRequest.getSeatNumber());

                return ResponseEntity.ok(ticket);
            }
        }
        return ResponseEntity.notFound().build();
    }


    // delete a ticket by id
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTicketById(@PathVariable int id) {
        for (Ticket ticket : tickets) {
            if (ticket.getTicketId() == id) {
                tickets.remove(ticket);
                return ResponseEntity.ok("Ticket has been deleted");
            }
        }
        return ResponseEntity.notFound().build();
    }
}
