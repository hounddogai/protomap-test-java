package com.acme.finance.spendctl.receipt.baseline;

public record ReceiptBaselineBookingDateOffsetAdjuster(double weight) implements ReceiptBaselineModifier {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(ReceiptBaseline item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
