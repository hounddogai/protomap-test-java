package com.acme.finance.cashmgmt.bankstatement.variance;

public record PendingBankStatementRollupCostOffsetAdjuster(double weight) implements PendingBankStatementRollupFactor {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(PendingBankStatementRollup item, double value) {
        return value + item.getCost() * weight;
    }
}
