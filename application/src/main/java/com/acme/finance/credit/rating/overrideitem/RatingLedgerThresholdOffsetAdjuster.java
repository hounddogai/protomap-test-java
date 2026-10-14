package com.acme.finance.credit.rating.overrideitem;

public record RatingLedgerThresholdOffsetAdjuster(double weight) implements RatingLedgerModifier {
    @Override
    public String describe() {
        return String.format("plus threshold times %s", weight);
    }

    @Override
    public double adjust(RatingLedger item, double value) {
        return value + item.getThreshold() * weight;
    }
}
