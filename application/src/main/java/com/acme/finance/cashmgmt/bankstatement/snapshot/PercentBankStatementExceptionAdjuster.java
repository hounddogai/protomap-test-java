package com.acme.finance.cashmgmt.bankstatement.snapshot;

public record PercentBankStatementExceptionAdjuster(double percent) implements BankStatementExceptionFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BankStatementException item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
