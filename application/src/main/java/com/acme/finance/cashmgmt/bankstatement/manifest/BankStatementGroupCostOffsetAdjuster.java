package com.acme.finance.cashmgmt.bankstatement.manifest;

public record BankStatementGroupCostOffsetAdjuster(double weight) implements BankStatementGroupFactor {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(BankStatementGroup item, double value) {
        return value + item.getCost() * weight;
    }
}
