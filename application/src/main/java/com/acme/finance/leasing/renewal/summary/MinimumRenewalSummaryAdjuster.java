package com.acme.finance.leasing.renewal.summary;

public record MinimumRenewalSummaryAdjuster(double minimum) implements RenewalSummaryAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RenewalSummary item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
