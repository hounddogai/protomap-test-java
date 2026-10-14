package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

public record CapBankStatementMetricAdjuster(double cap) implements BankStatementMetricFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BankStatementMetric item, double value) {
        return Math.min(value, cap);
    }
}
