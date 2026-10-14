package com.acme.finance.cashmgmt.bankstatement.recorditem;

public record BankStatementRecordBookingDateOffsetAdjuster(double weight) implements BankStatementRecordModifier {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(BankStatementRecord item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
