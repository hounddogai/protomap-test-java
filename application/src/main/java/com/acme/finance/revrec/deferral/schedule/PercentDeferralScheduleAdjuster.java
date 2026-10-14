package com.acme.finance.revrec.deferral.schedule;

public record PercentDeferralScheduleAdjuster(double percent) implements DeferralScheduleStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DeferralSchedule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
