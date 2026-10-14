package com.acme.finance.cashmgmt.bankstatement.entry;

public record MinimumBankStatementPolicyAdjuster(double minimum) implements BankStatementPolicyAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BankStatementPolicy item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
