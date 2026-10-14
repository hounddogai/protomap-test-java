package com.acme.finance.cashmgmt.bankstatement.metric;

public record MinimumGlobalBankStatementMetricAdjuster(double minimum) implements GlobalBankStatementMetricFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalBankStatementMetric item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
