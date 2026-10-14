package com.acme.finance.spendctl.policybreach.forecast;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachAllocationRequiredChecksumRule(String message) implements PolicyBreachAllocationRule {
    @Override
    public List<String> check(PolicyBreachAllocation item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
