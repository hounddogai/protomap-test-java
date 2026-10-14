package com.acme.finance.revrec.schedule.notice;

public record PercentAdaptiveSchedulePlanAdjuster(double percent) implements AdaptiveSchedulePlanFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptiveSchedulePlan item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
