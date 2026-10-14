package com.acme.finance.revrec.billing.score;

public record MinimumBillingScoreAdjuster(double minimum) implements BillingScoreAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BillingScore item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
