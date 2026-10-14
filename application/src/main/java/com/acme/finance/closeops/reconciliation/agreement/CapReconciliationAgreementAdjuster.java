package com.acme.finance.closeops.reconciliation.agreement;

public record CapReconciliationAgreementAdjuster(double cap) implements ReconciliationAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ReconciliationAgreement item, double value) {
        return Math.min(value, cap);
    }
}
