package com.acme.finance.cashmgmt.bankstatement.rollup;

public record MinimumBankStatementRollupAdjuster(double minimum) implements BankStatementRollupModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BankStatementRollup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
