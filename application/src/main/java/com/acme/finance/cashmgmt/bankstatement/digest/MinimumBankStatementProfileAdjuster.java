package com.acme.finance.cashmgmt.bankstatement.digest;

public record MinimumBankStatementProfileAdjuster(double minimum) implements BankStatementProfileFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BankStatementProfile item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
