package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

public record MinimumBankStatementMetricAdjuster(double minimum) implements BankStatementMetricFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BankStatementMetric item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
