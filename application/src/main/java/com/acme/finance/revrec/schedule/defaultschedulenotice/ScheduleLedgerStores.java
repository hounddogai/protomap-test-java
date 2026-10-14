package com.acme.finance.revrec.schedule.defaultschedulenotice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduleLedgerStores {
    private ScheduleLedgerStores() {}

    public static ScheduleLedgerStore newMemoryScheduleLedgerStore() {
        return new MemoryScheduleLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduleLedgerStore newCachedScheduleLedgerStore(ScheduleLedgerStore inner, int ttl, Clock clock) {
        return new CachedScheduleLedgerStore(inner, Caches.<ScheduleLedger>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ScheduleLedger> findScheduleLedgers(ScheduleLedgerStore store, ScheduleLedgerQuery query) {
        return query.apply(store.list());
    }
}
