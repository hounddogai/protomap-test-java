package com.acme.finance.spendctl.policybreach.forecast;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachAllocationRequiredCodeRule(String message) implements PolicyBreachAllocationRule {
    @Override
    public List<String> check(PolicyBreachAllocation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
