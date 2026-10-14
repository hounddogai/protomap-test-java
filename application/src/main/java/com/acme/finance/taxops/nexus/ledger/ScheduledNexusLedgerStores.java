package com.acme.finance.taxops.nexus.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledNexusLedgerStores {
    private ScheduledNexusLedgerStores() {}

    public static ScheduledNexusLedgerStore newMemoryScheduledNexusLedgerStore() {
        return new MemoryScheduledNexusLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledNexusLedgerStore newCachedScheduledNexusLedgerStore(ScheduledNexusLedgerStore inner, int ttl, Clock clock) {
        return new CachedScheduledNexusLedgerStore(
                inner,
                Caches.<ScheduledNexusLedger>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledNexusLedger> findScheduledNexusLedgers(ScheduledNexusLedgerStore store, ScheduledNexusLedgerQuery query) {
        return query.apply(store.list());
    }
}
