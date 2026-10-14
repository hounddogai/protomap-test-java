package com.acme.finance.credit.creditline.recorditem;

public record CreditLineRecordBookingDateOffsetAdjuster(double weight) implements CreditLineRecordFactor {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(CreditLineRecord item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
