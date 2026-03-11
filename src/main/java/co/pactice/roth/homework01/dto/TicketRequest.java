package co.pactice.roth.homework01.dto;

import co.pactice.roth.homework01.model.TicketStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TicketRequest {
    private String passengerName;
    private String travelDate;
    private String sourceStation;
    private String destinationStation;
    private double price;
    private boolean paymentStatus = false;
    private TicketStatus ticketStatus;
    private String seatNumber;
}
