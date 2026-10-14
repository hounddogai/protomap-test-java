package com.acme.finance.taxops.filing.segment;

import java.util.ArrayList;
import java.util.List;

public record LegacyFilingThresholdFloorValueRangeRule(double min, double max) implements LegacyFilingThresholdRule {
    @Override
    public List<String> check(LegacyFilingThreshold item) {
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
