package com.acme.finance.credit.collateral.collateralcycle;

import java.util.List;
import java.util.Optional;

/** Keeps collateral reservations by code. */
public interface CollateralReservationStore {
    Optional<CollateralReservation> find(String code);

    void save(CollateralReservation item);

    boolean remove(String code);

    List<CollateralReservation> list();
}
