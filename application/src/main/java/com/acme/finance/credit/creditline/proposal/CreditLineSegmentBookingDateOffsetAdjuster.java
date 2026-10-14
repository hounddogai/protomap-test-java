package com.acme.finance.credit.creditline.proposal;

public record CreditLineSegmentBookingDateOffsetAdjuster(double weight) implements CreditLineSegmentModifier {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(CreditLineSegment item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
