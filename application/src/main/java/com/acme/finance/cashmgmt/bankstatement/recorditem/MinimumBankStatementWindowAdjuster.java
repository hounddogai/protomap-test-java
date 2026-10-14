package com.acme.finance.cashmgmt.bankstatement.recorditem;

public record MinimumBankStatementWindowAdjuster(double minimum) implements BankStatementWindowStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BankStatementWindow item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
