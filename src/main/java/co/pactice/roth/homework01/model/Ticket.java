package co.pactice.roth.homework01.model;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Ticket {
    private int ticketId;
    private String passengerName;
    private String travelDate;
    private String sourceStation;
    private String destinationStation;
    private double price;
    private boolean paymentStatus = false;
    private TicketStatus ticketStatus;
    private String seatNumber;

}
