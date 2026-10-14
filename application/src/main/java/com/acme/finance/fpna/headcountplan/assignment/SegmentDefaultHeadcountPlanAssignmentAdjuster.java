package com.acme.finance.fpna.headcountplan.assignment;

import java.util.Map;

public record SegmentDefaultHeadcountPlanAssignmentAdjuster(
        Map<String, Double> factors) implements DefaultHeadcountPlanAssignmentFactor {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(DefaultHeadcountPlanAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
