package com.acme.finance.cashmgmt.liquidity.target;

import java.util.List;
import java.util.Optional;

/** Keeps liquidity scores by code. */
public interface LiquidityScoreStore {
    Optional<LiquidityScore> find(String code);

    void save(LiquidityScore item);

    boolean remove(String code);

    List<LiquidityScore> list();
}
