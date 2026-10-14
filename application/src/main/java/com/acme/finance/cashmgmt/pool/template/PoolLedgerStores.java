package com.acme.finance.cashmgmt.pool.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PoolLedgerStores {
    private PoolLedgerStores() {}

    public static PoolLedgerStore newMemoryPoolLedgerStore() {
        return new MemoryPoolLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static PoolLedgerStore newCachedPoolLedgerStore(PoolLedgerStore inner, int ttl, Clock clock) {
        return new CachedPoolLedgerStore(inner, Caches.<PoolLedger>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<PoolLedger> findPoolLedgers(PoolLedgerStore store, PoolLedgerQuery query) {
        return query.apply(store.list());
    }
}
