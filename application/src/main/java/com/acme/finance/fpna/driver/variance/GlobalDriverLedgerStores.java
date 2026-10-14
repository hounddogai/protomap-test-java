package com.acme.finance.fpna.driver.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalDriverLedgerStores {
    private GlobalDriverLedgerStores() {}

    public static GlobalDriverLedgerStore newMemoryGlobalDriverLedgerStore() {
        return new MemoryGlobalDriverLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalDriverLedgerStore newCachedGlobalDriverLedgerStore(GlobalDriverLedgerStore inner, int ttl, Clock clock) {
        return new CachedGlobalDriverLedgerStore(inner, Caches.<GlobalDriverLedger>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<GlobalDriverLedger> findGlobalDriverLedgers(GlobalDriverLedgerStore store, GlobalDriverLedgerQuery query) {
        return query.apply(store.list());
    }
}
