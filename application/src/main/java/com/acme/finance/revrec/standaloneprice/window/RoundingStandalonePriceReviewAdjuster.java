package com.acme.finance.revrec.standaloneprice.window;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStandalonePriceReviewAdjuster(double step) implements StandalonePriceReviewFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StandalonePriceReview item, double value) {
        return Numbers.roundTo(value, step);
    }
}
