package com.acme.finance.spendctl.policybreach.baseline;

import java.util.ArrayList;
import java.util.List;

public record TieredPolicyBreachReservationRequiredChecksumRule(
        String message) implements TieredPolicyBreachReservationRule {
    @Override
    public List<String> check(TieredPolicyBreachReservation item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
