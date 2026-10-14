package com.acme.finance.cashmgmt.liquidity.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps liquidity reservations by code. */
public interface LiquidityReservationStore {
    Optional<LiquidityReservation> find(String code);

    void save(LiquidityReservation item);

    boolean remove(String code);

    List<LiquidityReservation> list();
}
