package com.acme.finance.cashmgmt.bankstatement.variance;

public record BankStatementRuleBatchSizeOffsetAdjuster(double weight) implements BankStatementRuleFactor {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(BankStatementRule item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
