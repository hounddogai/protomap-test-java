package com.acme.finance.credit.covenant.claim;

public record PercentCovenantBundleAdjuster(double percent) implements CovenantBundleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CovenantBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
