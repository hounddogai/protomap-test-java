package com.acme.finance.cashmgmt.bankstatement.variance;

public record MinimumBankStatementVarianceAdjuster(double minimum) implements BankStatementVarianceStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BankStatementVariance item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
