package com.acme.finance.cashmgmt.bankstatement.manifest;

public record RegionalBankStatementEntryLimitOffsetAdjuster(
        double weight) implements RegionalBankStatementEntryModifier {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(RegionalBankStatementEntry item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
