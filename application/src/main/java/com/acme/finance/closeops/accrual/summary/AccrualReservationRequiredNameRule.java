package com.acme.finance.closeops.accrual.summary;

import java.util.ArrayList;
import java.util.List;

public record AccrualReservationRequiredNameRule(String message) implements AccrualReservationRule {
    @Override
    public List<String> check(AccrualReservation item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
