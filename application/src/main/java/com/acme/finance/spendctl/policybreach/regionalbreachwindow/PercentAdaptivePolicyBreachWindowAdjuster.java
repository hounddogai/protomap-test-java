package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

public record PercentAdaptivePolicyBreachWindowAdjuster(double percent) implements AdaptivePolicyBreachWindowStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptivePolicyBreachWindow item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
