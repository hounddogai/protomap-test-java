package com.acme.finance.cashmgmt.liquidity.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps liquidity checkpoints by code. */
public interface LiquidityCheckpointStore {
    Optional<LiquidityCheckpoint> find(String code);

    void save(LiquidityCheckpoint item);

    boolean remove(String code);

    List<LiquidityCheckpoint> list();
}
