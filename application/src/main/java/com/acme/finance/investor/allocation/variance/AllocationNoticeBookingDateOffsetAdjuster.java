package com.acme.finance.investor.allocation.variance;

public record AllocationNoticeBookingDateOffsetAdjuster(double weight) implements AllocationNoticeFactor {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(AllocationNotice item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
