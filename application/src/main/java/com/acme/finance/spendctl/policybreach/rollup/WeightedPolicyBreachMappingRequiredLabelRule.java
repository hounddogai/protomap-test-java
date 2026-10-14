package com.acme.finance.spendctl.policybreach.rollup;

import java.util.ArrayList;
import java.util.List;

public record WeightedPolicyBreachMappingRequiredLabelRule(String message) implements WeightedPolicyBreachMappingRule {
    @Override
    public List<String> check(WeightedPolicyBreachMapping item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
