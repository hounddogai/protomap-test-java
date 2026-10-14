package com.acme.finance.credit.collateral.segment;

/** One step of the batched collateral segment calculation. */
public interface BatchedCollateralSegmentStep {
    String describe();

    double adjust(BatchedCollateralSegment item, double value);
}
