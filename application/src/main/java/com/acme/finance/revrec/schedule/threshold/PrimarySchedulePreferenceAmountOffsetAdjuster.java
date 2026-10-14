package com.acme.finance.revrec.schedule.threshold;

public record PrimarySchedulePreferenceAmountOffsetAdjuster(double weight) implements PrimarySchedulePreferenceStep {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(PrimarySchedulePreference item, double value) {
        return value + item.getAmount() * weight;
    }
}
