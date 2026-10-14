package com.acme.finance.cashmgmt.liquidity.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps batched liquidity reservations by code. */
public interface BatchedLiquidityReservationStore {
    Optional<BatchedLiquidityReservation> find(String code);

    void save(BatchedLiquidityReservation item);

    boolean remove(String code);

    List<BatchedLiquidityReservation> list();
}
