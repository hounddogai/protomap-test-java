package com.acme.finance.fpna.variance.variancemanifest;

public record VarianceScheduleMinimumOffsetAdjuster(double weight) implements VarianceScheduleStep {
    @Override
    public String describe() {
        return String.format("plus minimum times %s", weight);
    }

    @Override
    public double adjust(VarianceSchedule item, double value) {
        return value + item.getMinimum() * weight;
    }
}
