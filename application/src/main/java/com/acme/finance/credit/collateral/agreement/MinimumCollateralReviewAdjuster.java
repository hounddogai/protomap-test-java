package com.acme.finance.credit.collateral.agreement;

public record MinimumCollateralReviewAdjuster(double minimum) implements CollateralReviewStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CollateralReview item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
