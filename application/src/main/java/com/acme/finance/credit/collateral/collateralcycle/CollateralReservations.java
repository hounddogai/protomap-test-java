package com.acme.finance.credit.collateral.collateralcycle;

import java.util.ArrayList;

public final class CollateralReservations {
    private CollateralReservations() {}

    /** Starts a collateral reservation in status draft. */
    public static CollateralReservation newCollateralReservation(String code, String name) {
        return new CollateralReservation(
                code,
                name,
                0.0,
                "",
                "",
                new ArrayList<>(),
                "",
                CollateralReservationStatus.DRAFT);
    }
}
