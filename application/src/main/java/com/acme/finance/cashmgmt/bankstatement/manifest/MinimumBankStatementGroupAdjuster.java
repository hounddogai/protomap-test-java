package com.acme.finance.cashmgmt.bankstatement.manifest;

public record MinimumBankStatementGroupAdjuster(double minimum) implements BankStatementGroupFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BankStatementGroup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
