package com.acme.finance.cashmgmt.bankstatement.draft;

public record BankStatementAgreementGraceDaysOffsetAdjuster(double weight) implements BankStatementAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(BankStatementAgreement item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
