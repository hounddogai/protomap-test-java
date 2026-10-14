package com.acme.finance.taxops.filing.segment;

import java.util.ArrayList;
import java.util.List;

public record FilingSegmentFloorValueRangeRule(double min, double max) implements FilingSegmentRule {
    @Override
    public List<String> check(FilingSegment item) {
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
