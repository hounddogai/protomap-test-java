package com.acme.finance.fpna.allocation.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record AllocationOverrideExposureRangeRule(double min, double max) implements AllocationOverrideRule {
    @Override
    public List<String> check(AllocationOverride item) {
        double value = item.getExposure();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("exposure %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
