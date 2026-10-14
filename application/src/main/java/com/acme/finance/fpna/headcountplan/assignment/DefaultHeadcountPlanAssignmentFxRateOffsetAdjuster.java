package com.acme.finance.fpna.headcountplan.assignment;

public record DefaultHeadcountPlanAssignmentFxRateOffsetAdjuster(
        double weight) implements DefaultHeadcountPlanAssignmentFactor {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(DefaultHeadcountPlanAssignment item, double value) {
        return value + item.getFxRate() * weight;
    }
}
