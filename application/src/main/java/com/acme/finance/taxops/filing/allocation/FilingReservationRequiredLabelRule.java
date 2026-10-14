package com.acme.finance.taxops.filing.allocation;

import java.util.ArrayList;
import java.util.List;

public record FilingReservationRequiredLabelRule(String message) implements FilingReservationRule {
    @Override
    public List<String> check(FilingReservation item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
