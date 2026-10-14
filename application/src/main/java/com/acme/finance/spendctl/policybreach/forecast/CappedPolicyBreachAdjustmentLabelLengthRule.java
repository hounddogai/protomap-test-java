package com.acme.finance.spendctl.policybreach.forecast;

import java.util.ArrayList;
import java.util.List;

public record CappedPolicyBreachAdjustmentLabelLengthRule(int maxLength) implements CappedPolicyBreachAdjustmentRule {
    @Override
    public List<String> check(CappedPolicyBreachAdjustment item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
