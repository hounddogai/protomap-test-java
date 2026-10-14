package com.acme.finance.credit.collateral.collateralcycle;

import java.util.List;

/** A rule a collateral reservation must pass. Check returns its problems, or none. */
public interface CollateralReservationRule {
    List<String> check(CollateralReservation item);
}
