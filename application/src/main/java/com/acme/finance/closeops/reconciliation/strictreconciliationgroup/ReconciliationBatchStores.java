package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReconciliationBatchStores {
    private ReconciliationBatchStores() {}

    public static ReconciliationBatchStore newMemoryReconciliationBatchStore() {
        return new MemoryReconciliationBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReconciliationBatchStore newCachedReconciliationBatchStore(ReconciliationBatchStore inner, int ttl, Clock clock) {
        return new CachedReconciliationBatchStore(
                inner,
                Caches.<ReconciliationBatch>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ReconciliationBatch> findReconciliationBatches(ReconciliationBatchStore store, ReconciliationBatchQuery query) {
        return query.apply(store.list());
    }
}
