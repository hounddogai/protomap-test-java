package com.acme.finance.revrec.schedule.metric;

public record PercentCappedScheduleBundleAdjuster(double percent) implements CappedScheduleBundleFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedScheduleBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
