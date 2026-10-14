package com.acme.finance.closeops.reconciliation.agreement;

public record PercentReconciliationAgreementAdjuster(double percent) implements ReconciliationAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ReconciliationAgreement item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
