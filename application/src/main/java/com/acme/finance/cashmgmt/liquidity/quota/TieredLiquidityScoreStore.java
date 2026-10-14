package com.acme.finance.cashmgmt.liquidity.quota;

import java.util.List;
import java.util.Optional;

/** Keeps tiered liquidity scores by code. */
public interface TieredLiquidityScoreStore {
    Optional<TieredLiquidityScore> find(String code);

    void save(TieredLiquidityScore item);

    boolean remove(String code);

    List<TieredLiquidityScore> list();
}
