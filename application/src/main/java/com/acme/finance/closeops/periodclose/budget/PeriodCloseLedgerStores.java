package com.acme.finance.closeops.periodclose.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PeriodCloseLedgerStores {
    private PeriodCloseLedgerStores() {}

    public static PeriodCloseLedgerStore newMemoryPeriodCloseLedgerStore() {
        return new MemoryPeriodCloseLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static PeriodCloseLedgerStore newCachedPeriodCloseLedgerStore(PeriodCloseLedgerStore inner, int ttl, Clock clock) {
        return new CachedPeriodCloseLedgerStore(inner, Caches.<PeriodCloseLedger>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<PeriodCloseLedger> findPeriodCloseLedgers(PeriodCloseLedgerStore store, PeriodCloseLedgerQuery query) {
        return query.apply(store.list());
    }
}
