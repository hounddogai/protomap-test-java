package com.acme.finance.investor.allocation.allocationassignment;

import java.util.ArrayList;
import java.util.List;

public record GlobalAllocationEntryDurationMinutesRangeRule(int min, int max) implements GlobalAllocationEntryRule {
    @Override
    public List<String> check(GlobalAllocationEntry item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
