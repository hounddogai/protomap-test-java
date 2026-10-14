package com.acme.finance.cashmgmt.bankstatement.batch;

public record BankStatementBatchAmountOffsetAdjuster(double weight) implements BankStatementBatchModifier {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(BankStatementBatch item, double value) {
        return value + item.getAmount() * weight;
    }
}
