package com.acme.finance.cashmgmt.bankstatement.entry;

public record BankStatementScoreCostOffsetAdjuster(double weight) implements BankStatementScoreModifier {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(BankStatementScore item, double value) {
        return value + item.getCost() * weight;
    }
}
