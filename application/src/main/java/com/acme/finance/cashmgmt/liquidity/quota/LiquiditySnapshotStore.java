package com.acme.finance.cashmgmt.liquidity.quota;

import java.util.List;
import java.util.Optional;

/** Keeps liquidity snapshots by code. */
public interface LiquiditySnapshotStore {
    Optional<LiquiditySnapshot> find(String code);

    void save(LiquiditySnapshot item);

    boolean remove(String code);

    List<LiquiditySnapshot> list();
}
