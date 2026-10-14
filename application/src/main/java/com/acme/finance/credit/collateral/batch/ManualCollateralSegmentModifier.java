package com.acme.finance.credit.collateral.batch;

/** One step of the manual collateral segment calculation. */
public interface ManualCollateralSegmentModifier {
    String describe();

    double adjust(ManualCollateralSegment item, double value);
}
