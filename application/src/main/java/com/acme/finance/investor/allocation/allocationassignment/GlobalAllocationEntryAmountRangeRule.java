package com.acme.finance.investor.allocation.allocationassignment;

import java.util.ArrayList;
import java.util.List;

public record GlobalAllocationEntryAmountRangeRule(double min, double max) implements GlobalAllocationEntryRule {
    @Override
    public List<String> check(GlobalAllocationEntry item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
