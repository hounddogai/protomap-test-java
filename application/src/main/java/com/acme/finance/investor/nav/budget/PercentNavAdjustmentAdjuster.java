package com.acme.finance.investor.nav.budget;

public record PercentNavAdjustmentAdjuster(double percent) implements NavAdjustmentStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(NavAdjustment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
