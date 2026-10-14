package com.acme.finance.spendctl.spendlimit.allocation;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitAllocationRequiredNameRule(String message) implements SpendLimitAllocationRule {
    @Override
    public List<String> check(SpendLimitAllocation item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
