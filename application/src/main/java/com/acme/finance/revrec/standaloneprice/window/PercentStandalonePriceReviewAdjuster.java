package com.acme.finance.revrec.standaloneprice.window;

public record PercentStandalonePriceReviewAdjuster(double percent) implements StandalonePriceReviewFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StandalonePriceReview item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
