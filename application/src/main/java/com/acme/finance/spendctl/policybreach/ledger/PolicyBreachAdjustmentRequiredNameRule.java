package com.acme.finance.spendctl.policybreach.ledger;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachAdjustmentRequiredNameRule(String message) implements PolicyBreachAdjustmentRule {
    @Override
    public List<String> check(PolicyBreachAdjustment item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
