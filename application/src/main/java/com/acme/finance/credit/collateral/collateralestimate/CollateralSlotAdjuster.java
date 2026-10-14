package com.acme.finance.credit.collateral.collateralestimate;

/** One step of the collateral slot calculation. */
public interface CollateralSlotAdjuster {
    String describe();

    double adjust(CollateralSlot item, double value);
}
