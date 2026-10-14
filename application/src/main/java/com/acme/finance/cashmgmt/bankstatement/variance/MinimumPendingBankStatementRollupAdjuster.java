package com.acme.finance.cashmgmt.bankstatement.variance;

public record MinimumPendingBankStatementRollupAdjuster(double minimum) implements PendingBankStatementRollupFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingBankStatementRollup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
