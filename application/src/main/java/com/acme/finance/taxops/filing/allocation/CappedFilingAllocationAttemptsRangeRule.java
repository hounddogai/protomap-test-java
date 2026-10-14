package com.acme.finance.taxops.filing.allocation;

import java.util.ArrayList;
import java.util.List;

public record CappedFilingAllocationAttemptsRangeRule(int min, int max) implements CappedFilingAllocationRule {
    @Override
    public List<String> check(CappedFilingAllocation item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
