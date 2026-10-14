package com.acme.finance.revrec.schedule.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedScheduleLedgerStores {
    private BatchedScheduleLedgerStores() {}

    public static BatchedScheduleLedgerStore newMemoryBatchedScheduleLedgerStore() {
        return new MemoryBatchedScheduleLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedScheduleLedgerStore newCachedBatchedScheduleLedgerStore(BatchedScheduleLedgerStore inner, int ttl, Clock clock) {
        return new CachedBatchedScheduleLedgerStore(
                inner,
                Caches.<BatchedScheduleLedger>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<BatchedScheduleLedger> findBatchedScheduleLedgers(BatchedScheduleLedgerStore store, BatchedScheduleLedgerQuery query) {
        return query.apply(store.list());
    }
}
