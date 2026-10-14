package com.acme.finance.taxops.nexus.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedNexusLedgerStores {
    private BatchedNexusLedgerStores() {}

    public static BatchedNexusLedgerStore newMemoryBatchedNexusLedgerStore() {
        return new MemoryBatchedNexusLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedNexusLedgerStore newCachedBatchedNexusLedgerStore(BatchedNexusLedgerStore inner, int ttl, Clock clock) {
        return new CachedBatchedNexusLedgerStore(inner, Caches.<BatchedNexusLedger>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<BatchedNexusLedger> findBatchedNexusLedgers(BatchedNexusLedgerStore store, BatchedNexusLedgerQuery query) {
        return query.apply(store.list());
    }
}
