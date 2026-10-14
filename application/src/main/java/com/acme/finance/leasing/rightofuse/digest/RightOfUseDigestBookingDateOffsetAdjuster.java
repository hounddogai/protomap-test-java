package com.acme.finance.leasing.rightofuse.digest;

public record RightOfUseDigestBookingDateOffsetAdjuster(double weight) implements RightOfUseDigestModifier {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(RightOfUseDigest item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
