package com.acme.finance.cashmgmt.liquidity.profile;

import java.util.List;
import java.util.Optional;

/** Keeps liquidity exceptions by code. */
public interface LiquidityExceptionStore {
    Optional<LiquidityException> find(String code);

    void save(LiquidityException item);

    boolean remove(String code);

    List<LiquidityException> list();
}
