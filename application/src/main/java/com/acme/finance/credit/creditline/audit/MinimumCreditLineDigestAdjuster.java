package com.acme.finance.credit.creditline.audit;

public record MinimumCreditLineDigestAdjuster(double minimum) implements CreditLineDigestModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CreditLineDigest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
