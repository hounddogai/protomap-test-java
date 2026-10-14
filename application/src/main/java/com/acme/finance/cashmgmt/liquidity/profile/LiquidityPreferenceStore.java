package com.acme.finance.cashmgmt.liquidity.profile;

import java.util.List;
import java.util.Optional;

/** Keeps liquidity preferences by code. */
public interface LiquidityPreferenceStore {
    Optional<LiquidityPreference> find(String code);

    void save(LiquidityPreference item);

    boolean remove(String code);

    List<LiquidityPreference> list();
}
