package com.acme.finance.fpna.allocation.allocationoverride;

import java.util.ArrayList;
import java.util.List;

public record AllocationExceptionTenorDaysRangeRule(int min, int max) implements AllocationExceptionRule {
    @Override
    public List<String> check(AllocationException item) {
        int value = item.getTenorDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tenor days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
