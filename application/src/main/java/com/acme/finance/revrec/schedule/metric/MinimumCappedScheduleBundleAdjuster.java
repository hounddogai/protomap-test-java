package com.acme.finance.revrec.schedule.metric;

public record MinimumCappedScheduleBundleAdjuster(double minimum) implements CappedScheduleBundleFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CappedScheduleBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
