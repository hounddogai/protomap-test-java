package com.acme.finance.cashmgmt.cashposition.digest;

import java.util.ArrayList;
import java.util.List;

public record CashPositionAllocationRequiredTimezoneRule(String message) implements CashPositionAllocationRule {
    @Override
    public List<String> check(CashPositionAllocation item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
