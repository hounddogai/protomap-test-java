package com.acme.finance.credit.collateral.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCollateralReviewAdjuster(double step) implements CollateralReviewStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CollateralReview item, double value) {
        return Numbers.roundTo(value, step);
    }
}
