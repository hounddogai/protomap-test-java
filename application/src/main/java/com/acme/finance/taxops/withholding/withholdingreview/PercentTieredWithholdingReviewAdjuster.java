package com.acme.finance.taxops.withholding.withholdingreview;

public record PercentTieredWithholdingReviewAdjuster(double percent) implements TieredWithholdingReviewFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredWithholdingReview item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
