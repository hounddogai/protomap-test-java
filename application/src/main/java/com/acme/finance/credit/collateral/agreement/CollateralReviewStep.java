package com.acme.finance.credit.collateral.agreement;

/** One step of the collateral review calculation. */
public interface CollateralReviewStep {
    String describe();

    double adjust(CollateralReview item, double value);
}
