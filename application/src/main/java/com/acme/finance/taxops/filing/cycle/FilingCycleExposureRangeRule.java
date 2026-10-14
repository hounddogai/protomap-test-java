package com.acme.finance.taxops.filing.cycle;

import java.util.ArrayList;
import java.util.List;

public record FilingCycleExposureRangeRule(double min, double max) implements FilingCycleRule {
    @Override
    public List<String> check(FilingCycle item) {
        double value = item.getExposure();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("exposure %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
