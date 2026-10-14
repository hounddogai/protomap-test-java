package com.acme.finance.leasing.amortization.amortizationsummary;

public record MinimumAmortizationBatchAdjuster(double minimum) implements AmortizationBatchAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AmortizationBatch item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
