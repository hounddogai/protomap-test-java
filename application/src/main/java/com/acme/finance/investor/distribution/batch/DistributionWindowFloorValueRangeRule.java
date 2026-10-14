package com.acme.finance.investor.distribution.batch;

import java.util.ArrayList;
import java.util.List;

public record DistributionWindowFloorValueRangeRule(double min, double max) implements DistributionWindowRule {
    @Override
    public List<String> check(DistributionWindow item) {
        double value = item.getFloorValue();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("floor value %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("floor value %s is above %s", value, max));
        }
        return problems;
    }
}
