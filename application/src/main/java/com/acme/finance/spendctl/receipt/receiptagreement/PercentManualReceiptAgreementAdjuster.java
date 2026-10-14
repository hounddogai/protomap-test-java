package com.acme.finance.spendctl.receipt.receiptagreement;

public record PercentManualReceiptAgreementAdjuster(double percent) implements ManualReceiptAgreementStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ManualReceiptAgreement item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
