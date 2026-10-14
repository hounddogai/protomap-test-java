package com.acme.finance.cashmgmt.liquidity.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps global liquidity ledgers by code. */
public interface GlobalLiquidityLedgerStore {
    Optional<GlobalLiquidityLedger> find(String code);

    void save(GlobalLiquidityLedger item);

    boolean remove(String code);

    List<GlobalLiquidityLedger> list();
}
