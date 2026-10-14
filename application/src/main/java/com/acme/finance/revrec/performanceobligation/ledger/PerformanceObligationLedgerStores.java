package com.acme.finance.revrec.performanceobligation.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PerformanceObligationLedgerStores {
    private PerformanceObligationLedgerStores() {}

    public static PerformanceObligationLedgerStore newMemoryPerformanceObligationLedgerStore() {
        return new MemoryPerformanceObligationLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static PerformanceObligationLedgerStore newCachedPerformanceObligationLedgerStore(PerformanceObligationLedgerStore inner, int ttl, Clock clock) {
        return new CachedPerformanceObligationLedgerStore(
                inner,
                Caches.<PerformanceObligationLedger>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PerformanceObligationLedger> findPerformanceObligationLedgers(PerformanceObligationLedgerStore store, PerformanceObligationLedgerQuery query) {
        return query.apply(store.list());
    }
}
