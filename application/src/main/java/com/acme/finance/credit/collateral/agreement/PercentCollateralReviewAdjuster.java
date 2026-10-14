package com.acme.finance.credit.collateral.agreement;

public record PercentCollateralReviewAdjuster(double percent) implements CollateralReviewStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CollateralReview item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
