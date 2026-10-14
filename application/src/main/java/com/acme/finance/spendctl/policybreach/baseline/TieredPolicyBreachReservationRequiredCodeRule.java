package com.acme.finance.spendctl.policybreach.baseline;

import java.util.ArrayList;
import java.util.List;

public record TieredPolicyBreachReservationRequiredCodeRule(
        String message) implements TieredPolicyBreachReservationRule {
    @Override
    public List<String> check(TieredPolicyBreachReservation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
