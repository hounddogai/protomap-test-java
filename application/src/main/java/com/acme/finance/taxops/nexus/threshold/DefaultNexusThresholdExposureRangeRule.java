package com.acme.finance.taxops.nexus.threshold;

import java.util.ArrayList;
import java.util.List;

public record DefaultNexusThresholdExposureRangeRule(double min, double max) implements DefaultNexusThresholdRule {
    @Override
    public List<String> check(DefaultNexusThreshold item) {
        double value = item.getExposure();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("exposure %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("exposure %s is above %s", value, max));
        }
        return problems;
    }
}
