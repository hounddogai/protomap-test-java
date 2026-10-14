package com.acme.finance.cashmgmt.liquidity.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalLiquidityLedgerStores {
    private GlobalLiquidityLedgerStores() {}

    public static GlobalLiquidityLedgerStore newMemoryGlobalLiquidityLedgerStore() {
        return new MemoryGlobalLiquidityLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalLiquidityLedgerStore newCachedGlobalLiquidityLedgerStore(GlobalLiquidityLedgerStore inner, int ttl, Clock clock) {
        return new CachedGlobalLiquidityLedgerStore(
                inner,
                Caches.<GlobalLiquidityLedger>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<GlobalLiquidityLedger> findGlobalLiquidityLedgers(GlobalLiquidityLedgerStore store, GlobalLiquidityLedgerQuery query) {
        return query.apply(store.list());
    }
}
