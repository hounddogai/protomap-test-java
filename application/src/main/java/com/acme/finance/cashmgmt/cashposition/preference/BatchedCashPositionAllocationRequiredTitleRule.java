package com.acme.finance.cashmgmt.cashposition.preference;

import java.util.ArrayList;
import java.util.List;

public record BatchedCashPositionAllocationRequiredTitleRule(
        String message) implements BatchedCashPositionAllocationRule {
    @Override
    public List<String> check(BatchedCashPositionAllocation item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
