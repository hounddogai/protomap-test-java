package com.acme.finance.closeops.reconciliation.estimate;

public record MinimumDefaultReconciliationAgreementAdjuster(
        double minimum) implements DefaultReconciliationAgreementFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DefaultReconciliationAgreement item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
