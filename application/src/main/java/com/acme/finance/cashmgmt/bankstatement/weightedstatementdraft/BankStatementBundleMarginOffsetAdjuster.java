package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

public record BankStatementBundleMarginOffsetAdjuster(double weight) implements BankStatementBundleAdjuster {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(BankStatementBundle item, double value) {
        return value + item.getMargin() * weight;
    }
}
