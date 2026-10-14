package com.acme.finance.revrec.billing.score;

public record PercentBillingScoreAdjuster(double percent) implements BillingScoreAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BillingScore item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
