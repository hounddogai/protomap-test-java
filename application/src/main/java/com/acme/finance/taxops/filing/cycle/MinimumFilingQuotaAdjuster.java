package com.acme.finance.taxops.filing.cycle;

public record MinimumFilingQuotaAdjuster(double minimum) implements FilingQuotaFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FilingQuota item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
