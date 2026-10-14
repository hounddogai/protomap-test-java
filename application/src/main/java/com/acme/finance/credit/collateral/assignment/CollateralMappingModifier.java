package com.acme.finance.credit.collateral.assignment;

/** One step of the collateral mapping calculation. */
public interface CollateralMappingModifier {
    String describe();

    double adjust(CollateralMapping item, double value);
}
