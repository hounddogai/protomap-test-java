package com.acme.finance.cashmgmt.bankstatement.draft;

public record BankStatementEntryVersionOffsetAdjuster(double weight) implements BankStatementEntryAdjuster {
    @Override
    public String describe() {
        return String.format("plus version times %s", weight);
    }

    @Override
    public double adjust(BankStatementEntry item, double value) {
        return value + (double) item.getVersion() * weight;
    }
}
