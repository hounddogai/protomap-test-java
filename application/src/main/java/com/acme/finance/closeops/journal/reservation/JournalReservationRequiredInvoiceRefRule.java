package com.acme.finance.closeops.journal.reservation;

import java.util.ArrayList;
import java.util.List;

public record JournalReservationRequiredInvoiceRefRule(String message) implements JournalReservationRule {
    @Override
    public List<String> check(JournalReservation item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
