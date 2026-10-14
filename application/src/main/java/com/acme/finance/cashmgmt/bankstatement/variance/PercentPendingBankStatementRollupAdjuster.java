package com.acme.finance.cashmgmt.bankstatement.variance;

public record PercentPendingBankStatementRollupAdjuster(double percent) implements PendingBankStatementRollupFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingBankStatementRollup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
