package com.acme.finance.cashmgmt.sweep.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackSweepLedgerStores {
    private FallbackSweepLedgerStores() {}

    public static FallbackSweepLedgerStore newMemoryFallbackSweepLedgerStore() {
        return new MemoryFallbackSweepLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackSweepLedgerStore newCachedFallbackSweepLedgerStore(FallbackSweepLedgerStore inner, int ttl, Clock clock) {
        return new CachedFallbackSweepLedgerStore(inner, Caches.<FallbackSweepLedger>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<FallbackSweepLedger> findFallbackSweepLedgers(FallbackSweepLedgerStore store, FallbackSweepLedgerQuery query) {
        return query.apply(store.list());
    }
}
