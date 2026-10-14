package com.acme.finance.taxops.nexus.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NexusLedgerStores {
    private NexusLedgerStores() {}

    public static NexusLedgerStore newMemoryNexusLedgerStore() {
        return new MemoryNexusLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static NexusLedgerStore newCachedNexusLedgerStore(NexusLedgerStore inner, int ttl, Clock clock) {
        return new CachedNexusLedgerStore(inner, Caches.<NexusLedger>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<NexusLedger> findNexusLedgers(NexusLedgerStore store, NexusLedgerQuery query) {
        return query.apply(store.list());
    }
}
