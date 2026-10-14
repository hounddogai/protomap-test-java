package com.acme.finance.closeops.reconciliation.agreement;

public record ReconciliationAgreementInterestRateOffsetAdjuster(
        double weight) implements ReconciliationAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(ReconciliationAgreement item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
