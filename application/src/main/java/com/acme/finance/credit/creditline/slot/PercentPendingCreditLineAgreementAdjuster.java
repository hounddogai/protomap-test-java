package com.acme.finance.credit.creditline.slot;

public record PercentPendingCreditLineAgreementAdjuster(double percent) implements PendingCreditLineAgreementFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingCreditLineAgreement item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
