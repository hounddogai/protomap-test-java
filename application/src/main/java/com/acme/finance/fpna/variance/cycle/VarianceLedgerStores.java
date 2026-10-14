package com.acme.finance.fpna.variance.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VarianceLedgerStores {
    private VarianceLedgerStores() {}

    public static VarianceLedgerStore newMemoryVarianceLedgerStore() {
        return new MemoryVarianceLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static VarianceLedgerStore newCachedVarianceLedgerStore(VarianceLedgerStore inner, int ttl, Clock clock) {
        return new CachedVarianceLedgerStore(inner, Caches.<VarianceLedger>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<VarianceLedger> findVarianceLedgers(VarianceLedgerStore store, VarianceLedgerQuery query) {
        return query.apply(store.list());
    }
}
