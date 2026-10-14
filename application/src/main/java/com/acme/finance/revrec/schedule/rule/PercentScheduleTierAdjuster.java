package com.acme.finance.revrec.schedule.rule;

public record PercentScheduleTierAdjuster(double percent) implements ScheduleTierStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduleTier item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
