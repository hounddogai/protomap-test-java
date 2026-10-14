package com.acme.finance.revrec.standaloneprice.window;

public record CapStandalonePriceReviewAdjuster(double cap) implements StandalonePriceReviewFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StandalonePriceReview item, double value) {
        return Math.min(value, cap);
    }
}
