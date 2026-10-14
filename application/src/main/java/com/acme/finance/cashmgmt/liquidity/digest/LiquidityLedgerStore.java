package com.acme.finance.cashmgmt.liquidity.digest;

import java.util.List;
import java.util.Optional;

/** Keeps liquidity ledgers by code. */
public interface LiquidityLedgerStore {
    Optional<LiquidityLedger> find(String code);

    void save(LiquidityLedger item);

    boolean remove(String code);

    List<LiquidityLedger> list();
}
