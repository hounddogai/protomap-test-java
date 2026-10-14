package com.acme.finance.fpna.allocation.bundle;

import java.util.ArrayList;
import java.util.List;

public record BatchedAllocationEntryExposureRangeRule(double min, double max) implements BatchedAllocationEntryRule {
    @Override
    public List<String> check(BatchedAllocationEntry item) {
        double value = item.getExposure();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("exposure %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
