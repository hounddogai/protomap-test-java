package com.acme.finance.leasing.remeasurement.agreement;

import java.util.ArrayList;
import java.util.List;

public record RemeasurementProfileMaximumRangeRule(double min, double max) implements RemeasurementProfileRule {
    @Override
    public List<String> check(RemeasurementProfile item) {
        double value = item.getMaximum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("maximum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("maximum %s is above %s", value, max));
        }
        return problems;
    }
}
