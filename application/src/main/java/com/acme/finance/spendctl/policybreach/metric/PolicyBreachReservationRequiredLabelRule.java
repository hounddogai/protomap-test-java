package com.acme.finance.spendctl.policybreach.metric;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachReservationRequiredLabelRule(String message) implements PolicyBreachReservationRule {
    @Override
    public List<String> check(PolicyBreachReservation item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
