package com.acme.finance.taxops.filing.recorditem;

public record FilingRecordBookingDateOffsetAdjuster(double weight) implements FilingRecordStep {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(FilingRecord item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
