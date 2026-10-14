package com.acme.finance.fpna.headcountplan.assignment;

public record PercentDefaultHeadcountPlanAssignmentAdjuster(
        double percent) implements DefaultHeadcountPlanAssignmentFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DefaultHeadcountPlanAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
