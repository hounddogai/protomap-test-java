package com.acme.finance.closeops.accrual.window;

import java.util.ArrayList;
import java.util.List;

public record AccrualAllocationBatchSizeRangeRule(int min, int max) implements AccrualAllocationRule {
    @Override
    public List<String> check(AccrualAllocation item) {
        int value = item.getBatchSize();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("batch size %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
