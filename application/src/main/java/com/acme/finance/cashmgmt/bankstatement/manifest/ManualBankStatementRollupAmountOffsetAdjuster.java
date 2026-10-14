package com.acme.finance.cashmgmt.bankstatement.manifest;

public record ManualBankStatementRollupAmountOffsetAdjuster(
        double weight) implements ManualBankStatementRollupModifier {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(ManualBankStatementRollup item, double value) {
        return value + item.getAmount() * weight;
    }
}
