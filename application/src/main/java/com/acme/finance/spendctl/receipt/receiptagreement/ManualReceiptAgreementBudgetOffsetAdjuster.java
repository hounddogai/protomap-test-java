package com.acme.finance.spendctl.receipt.receiptagreement;

public record ManualReceiptAgreementBudgetOffsetAdjuster(double weight) implements ManualReceiptAgreementStep {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(ManualReceiptAgreement item, double value) {
        return value + item.getBudget() * weight;
    }
}
