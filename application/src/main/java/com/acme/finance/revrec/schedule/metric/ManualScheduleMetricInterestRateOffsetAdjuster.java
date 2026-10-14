package com.acme.finance.revrec.schedule.metric;

public record ManualScheduleMetricInterestRateOffsetAdjuster(double weight) implements ManualScheduleMetricModifier {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(ManualScheduleMetric item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
