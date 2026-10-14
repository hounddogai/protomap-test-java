package com.acme.finance.cashmgmt.bankstatement.digest;

public record BankStatementTargetQuantityOffsetAdjuster(double weight) implements BankStatementTargetAdjuster {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(BankStatementTarget item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
