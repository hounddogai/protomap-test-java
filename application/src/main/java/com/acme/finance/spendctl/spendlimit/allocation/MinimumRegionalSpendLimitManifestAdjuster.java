package com.acme.finance.spendctl.spendlimit.allocation;

public record MinimumRegionalSpendLimitManifestAdjuster(double minimum) implements RegionalSpendLimitManifestStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalSpendLimitManifest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
