package com.acme.finance.cashmgmt.bankstatement.digest;

public record BankStatementSlotCeilingOffsetAdjuster(double weight) implements BankStatementSlotFactor {
    @Override
    public String describe() {
        return String.format("plus ceiling times %s", weight);
    }

    @Override
    public double adjust(BankStatementSlot item, double value) {
        return value + item.getCeiling() * weight;
    }
}
