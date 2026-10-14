package com.acme.finance.spendctl.spendlimit.agreement;

public record MinimumSpendLimitManifestAdjuster(double minimum) implements SpendLimitManifestStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SpendLimitManifest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
