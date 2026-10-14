package com.acme.finance.spendctl.policybreach.rollup;

import java.util.ArrayList;
import java.util.List;

public record WeightedPolicyBreachMappingLabelLengthRule(int maxLength) implements WeightedPolicyBreachMappingRule {
    @Override
    public List<String> check(WeightedPolicyBreachMapping item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
