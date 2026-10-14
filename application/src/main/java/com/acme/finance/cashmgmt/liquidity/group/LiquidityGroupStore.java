package com.acme.finance.cashmgmt.liquidity.group;

import java.util.List;
import java.util.Optional;

/** Keeps liquidity groups by code. */
public interface LiquidityGroupStore {
    Optional<LiquidityGroup> find(String code);

    void save(LiquidityGroup item);

    boolean remove(String code);

    List<LiquidityGroup> list();
}
