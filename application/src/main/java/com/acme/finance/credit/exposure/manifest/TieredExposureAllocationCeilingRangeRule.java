package com.acme.finance.credit.exposure.manifest;

import java.util.ArrayList;
import java.util.List;

public record TieredExposureAllocationCeilingRangeRule(double min, double max) implements TieredExposureAllocationRule {
    @Override
    public List<String> check(TieredExposureAllocation item) {
        double value = item.getCeiling();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ceiling %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ceiling %s is above %s", value, max));
        }
        return problems;
    }
}
