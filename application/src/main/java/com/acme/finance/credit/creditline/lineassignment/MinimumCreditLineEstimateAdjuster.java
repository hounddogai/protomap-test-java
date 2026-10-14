package com.acme.finance.credit.creditline.lineassignment;

public record MinimumCreditLineEstimateAdjuster(double minimum) implements CreditLineEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CreditLineEstimate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
