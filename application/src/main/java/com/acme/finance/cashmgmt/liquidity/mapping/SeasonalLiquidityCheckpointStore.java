package com.acme.finance.cashmgmt.liquidity.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal liquidity checkpoints by code. */
public interface SeasonalLiquidityCheckpointStore {
    Optional<SeasonalLiquidityCheckpoint> find(String code);

    void save(SeasonalLiquidityCheckpoint item);

    boolean remove(String code);

    List<SeasonalLiquidityCheckpoint> list();
}
