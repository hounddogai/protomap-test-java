package com.acme.finance.taxops.withholding.bundle;

import java.util.ArrayList;
import java.util.List;

public record WithholdingThresholdExposureRangeRule(double min, double max) implements WithholdingThresholdRule {
    @Override
    public List<String> check(WithholdingThreshold item) {
        double value = item.getExposure();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("exposure %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
