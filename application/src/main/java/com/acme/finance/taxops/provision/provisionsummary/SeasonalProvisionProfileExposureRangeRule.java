package com.acme.finance.taxops.provision.provisionsummary;

import java.util.ArrayList;
import java.util.List;

public record SeasonalProvisionProfileExposureRangeRule(
        double min,
        double max) implements SeasonalProvisionProfileRule {
    @Override
    public List<String> check(SeasonalProvisionProfile item) {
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
