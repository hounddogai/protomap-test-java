package com.acme.finance.spendctl.policybreach.baseline;

import java.util.ArrayList;
import java.util.List;

public record TieredPolicyBreachReservationRequiredLabelRule(
        String message) implements TieredPolicyBreachReservationRule {
    @Override
    public List<String> check(TieredPolicyBreachReservation item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
