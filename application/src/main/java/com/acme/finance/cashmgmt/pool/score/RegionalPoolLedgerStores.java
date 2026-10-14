package com.acme.finance.cashmgmt.pool.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalPoolLedgerStores {
    private RegionalPoolLedgerStores() {}

    public static RegionalPoolLedgerStore newMemoryRegionalPoolLedgerStore() {
        return new MemoryRegionalPoolLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalPoolLedgerStore newCachedRegionalPoolLedgerStore(RegionalPoolLedgerStore inner, int ttl, Clock clock) {
        return new CachedRegionalPoolLedgerStore(inner, Caches.<RegionalPoolLedger>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<RegionalPoolLedger> findRegionalPoolLedgers(RegionalPoolLedgerStore store, RegionalPoolLedgerQuery query) {
        return query.apply(store.list());
    }
}
