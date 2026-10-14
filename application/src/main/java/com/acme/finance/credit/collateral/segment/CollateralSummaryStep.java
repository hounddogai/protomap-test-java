package com.acme.finance.credit.collateral.segment;

/** One step of the collateral summary calculation. */
public interface CollateralSummaryStep {
    String describe();

    double adjust(CollateralSummary item, double value);
}
