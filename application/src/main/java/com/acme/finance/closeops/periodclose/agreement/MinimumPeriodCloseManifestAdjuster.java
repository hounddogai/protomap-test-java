package com.acme.finance.closeops.periodclose.agreement;

public record MinimumPeriodCloseManifestAdjuster(double minimum) implements PeriodCloseManifestStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PeriodCloseManifest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
