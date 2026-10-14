package com.acme.finance.fpna.driver.window;

import java.util.ArrayList;
import java.util.List;

public record ManualDriverMetricExposureRangeRule(double min, double max) implements ManualDriverMetricRule {
    @Override
    public List<String> check(ManualDriverMetric item) {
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
