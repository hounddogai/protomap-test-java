package com.acme.finance.credit.collateral.threshold;

/** One step of the pending collateral metric calculation. */
public interface PendingCollateralMetricStep {
    String describe();

    double adjust(PendingCollateralMetric item, double value);
}
