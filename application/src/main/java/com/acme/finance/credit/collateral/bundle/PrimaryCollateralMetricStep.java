package com.acme.finance.credit.collateral.bundle;

/** One step of the primary collateral metric calculation. */
public interface PrimaryCollateralMetricStep {
    String describe();

    double adjust(PrimaryCollateralMetric item, double value);
}
