package com.acme.finance.cashmgmt.liquidity.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LiquidityLedgerStores {
    private LiquidityLedgerStores() {}

    public static LiquidityLedgerStore newMemoryLiquidityLedgerStore() {
        return new MemoryLiquidityLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static LiquidityLedgerStore newCachedLiquidityLedgerStore(LiquidityLedgerStore inner, int ttl, Clock clock) {
        return new CachedLiquidityLedgerStore(inner, Caches.<LiquidityLedger>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<LiquidityLedger> findLiquidityLedgers(LiquidityLedgerStore store, LiquidityLedgerQuery query) {
        return query.apply(store.list());
    }
}
