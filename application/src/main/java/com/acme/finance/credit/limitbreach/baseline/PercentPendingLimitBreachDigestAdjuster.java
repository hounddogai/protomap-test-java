package com.acme.finance.credit.limitbreach.baseline;

public record PercentPendingLimitBreachDigestAdjuster(double percent) implements PendingLimitBreachDigestModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingLimitBreachDigest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
