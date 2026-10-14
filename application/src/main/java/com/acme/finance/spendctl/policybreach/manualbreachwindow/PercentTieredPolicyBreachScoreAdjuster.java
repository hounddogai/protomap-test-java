package com.acme.finance.spendctl.policybreach.manualbreachwindow;

public record PercentTieredPolicyBreachScoreAdjuster(double percent) implements TieredPolicyBreachScoreAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredPolicyBreachScore item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
