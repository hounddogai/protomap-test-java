package com.acme.finance.credit.creditline.budget;

public record PercentCreditLineAgreementAdjuster(double percent) implements CreditLineAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CreditLineAgreement item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
