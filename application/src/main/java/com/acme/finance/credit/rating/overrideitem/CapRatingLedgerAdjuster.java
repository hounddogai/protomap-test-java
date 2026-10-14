package com.acme.finance.credit.rating.overrideitem;

public record CapRatingLedgerAdjuster(double cap) implements RatingLedgerModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RatingLedger item, double value) {
        return Math.min(value, cap);
    }
}
