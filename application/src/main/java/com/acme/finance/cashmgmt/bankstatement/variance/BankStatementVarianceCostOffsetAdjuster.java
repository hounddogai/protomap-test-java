package com.acme.finance.cashmgmt.bankstatement.variance;

public record BankStatementVarianceCostOffsetAdjuster(double weight) implements BankStatementVarianceStep {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(BankStatementVariance item, double value) {
        return value + item.getCost() * weight;
    }
}
