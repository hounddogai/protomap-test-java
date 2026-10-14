package com.acme.finance.cashmgmt.bankstatement.entry;

public record PercentBankStatementScoreAdjuster(double percent) implements BankStatementScoreModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BankStatementScore item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
