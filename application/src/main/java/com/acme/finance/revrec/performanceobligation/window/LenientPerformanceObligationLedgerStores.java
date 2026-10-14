package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientPerformanceObligationLedgerStores {
    private LenientPerformanceObligationLedgerStores() {}

    public static LenientPerformanceObligationLedgerStore newMemoryLenientPerformanceObligationLedgerStore() {
        return new MemoryLenientPerformanceObligationLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientPerformanceObligationLedgerStore newCachedLenientPerformanceObligationLedgerStore(LenientPerformanceObligationLedgerStore inner, int ttl, Clock clock) {
        return new CachedLenientPerformanceObligationLedgerStore(
                inner,
                Caches.<LenientPerformanceObligationLedger>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<LenientPerformanceObligationLedger> findLenientPerformanceObligationLedgers(LenientPerformanceObligationLedgerStore store, LenientPerformanceObligationLedgerQuery query) {
        return query.apply(store.list());
    }
}
