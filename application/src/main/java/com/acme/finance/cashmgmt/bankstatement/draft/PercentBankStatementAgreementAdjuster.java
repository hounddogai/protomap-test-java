package com.acme.finance.cashmgmt.bankstatement.draft;

public record PercentBankStatementAgreementAdjuster(double percent) implements BankStatementAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BankStatementAgreement item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
