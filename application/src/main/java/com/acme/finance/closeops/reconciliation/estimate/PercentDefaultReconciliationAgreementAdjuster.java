package com.acme.finance.closeops.reconciliation.estimate;

public record PercentDefaultReconciliationAgreementAdjuster(
        double percent) implements DefaultReconciliationAgreementFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DefaultReconciliationAgreement item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
