package com.acme.finance.credit.limitbreach.baseline;

public record MinimumPendingLimitBreachDigestAdjuster(double minimum) implements PendingLimitBreachDigestModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingLimitBreachDigest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
