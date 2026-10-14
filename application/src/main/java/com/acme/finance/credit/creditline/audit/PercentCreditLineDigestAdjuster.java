package com.acme.finance.credit.creditline.audit;

public record PercentCreditLineDigestAdjuster(double percent) implements CreditLineDigestModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CreditLineDigest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
