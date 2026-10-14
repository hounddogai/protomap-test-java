package com.acme.finance.cashmgmt.liquidity.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps tiered liquidity preferences by code. */
public interface TieredLiquidityPreferenceStore {
    Optional<TieredLiquidityPreference> find(String code);

    void save(TieredLiquidityPreference item);

    boolean remove(String code);

    List<TieredLiquidityPreference> list();
}
