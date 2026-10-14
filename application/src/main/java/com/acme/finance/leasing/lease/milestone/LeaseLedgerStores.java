package com.acme.finance.leasing.lease.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LeaseLedgerStores {
    private LeaseLedgerStores() {}

    public static LeaseLedgerStore newMemoryLeaseLedgerStore() {
        return new MemoryLeaseLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static LeaseLedgerStore newCachedLeaseLedgerStore(LeaseLedgerStore inner, int ttl, Clock clock) {
        return new CachedLeaseLedgerStore(inner, Caches.<LeaseLedger>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<LeaseLedger> findLeaseLedgers(LeaseLedgerStore store, LeaseLedgerQuery query) {
        return query.apply(store.list());
    }
}
