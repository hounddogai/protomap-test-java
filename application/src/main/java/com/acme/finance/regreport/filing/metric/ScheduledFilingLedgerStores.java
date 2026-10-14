package com.acme.finance.regreport.filing.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledFilingLedgerStores {
    private ScheduledFilingLedgerStores() {}

    public static ScheduledFilingLedgerStore newMemoryScheduledFilingLedgerStore() {
        return new MemoryScheduledFilingLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledFilingLedgerStore newCachedScheduledFilingLedgerStore(ScheduledFilingLedgerStore inner, int ttl, Clock clock) {
        return new CachedScheduledFilingLedgerStore(
                inner,
                Caches.<ScheduledFilingLedger>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledFilingLedger> findScheduledFilingLedgers(ScheduledFilingLedgerStore store, ScheduledFilingLedgerQuery query) {
        return query.apply(store.list());
    }
}
