package com.acme.finance.credit.creditline.target;

public record PercentFallbackCreditLineAgreementAdjuster(
        double percent) implements FallbackCreditLineAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackCreditLineAgreement item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
