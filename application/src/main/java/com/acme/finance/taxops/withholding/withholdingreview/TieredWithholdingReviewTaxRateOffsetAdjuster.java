package com.acme.finance.taxops.withholding.withholdingreview;

public record TieredWithholdingReviewTaxRateOffsetAdjuster(double weight) implements TieredWithholdingReviewFactor {
    @Override
    public String describe() {
        return String.format("plus tax rate times %s", weight);
    }

    @Override
    public double adjust(TieredWithholdingReview item, double value) {
        return value + item.getTaxRate() * weight;
    }
}
