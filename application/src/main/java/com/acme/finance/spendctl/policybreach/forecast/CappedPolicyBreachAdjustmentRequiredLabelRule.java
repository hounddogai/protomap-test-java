package com.acme.finance.spendctl.policybreach.forecast;

import java.util.ArrayList;
import java.util.List;

public record CappedPolicyBreachAdjustmentRequiredLabelRule(
        String message) implements CappedPolicyBreachAdjustmentRule {
    @Override
    public List<String> check(CappedPolicyBreachAdjustment item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
