package com.acme.finance.credit.collateral.collateralcycle;

/** One step of the collateral reservation calculation. */
public interface CollateralReservationModifier {
    String describe();

    double adjust(CollateralReservation item, double value);
}
