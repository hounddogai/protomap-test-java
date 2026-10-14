package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

public record PercentCappedBankStatementWindowAdjuster(double percent) implements CappedBankStatementWindowFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedBankStatementWindow item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
