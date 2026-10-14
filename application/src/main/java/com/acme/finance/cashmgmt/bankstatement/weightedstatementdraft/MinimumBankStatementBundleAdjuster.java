package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

public record MinimumBankStatementBundleAdjuster(double minimum) implements BankStatementBundleAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BankStatementBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
