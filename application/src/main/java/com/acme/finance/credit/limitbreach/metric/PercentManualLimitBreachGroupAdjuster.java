package com.acme.finance.credit.limitbreach.metric;

public record PercentManualLimitBreachGroupAdjuster(double percent) implements ManualLimitBreachGroupStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ManualLimitBreachGroup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
