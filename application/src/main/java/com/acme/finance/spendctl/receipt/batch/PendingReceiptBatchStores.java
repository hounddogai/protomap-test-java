package com.acme.finance.spendctl.receipt.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingReceiptBatchStores {
    private PendingReceiptBatchStores() {}

    public static PendingReceiptBatchStore newMemoryPendingReceiptBatchStore() {
        return new MemoryPendingReceiptBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingReceiptBatchStore newCachedPendingReceiptBatchStore(PendingReceiptBatchStore inner, int ttl, Clock clock) {
        return new CachedPendingReceiptBatchStore(
                inner,
                Caches.<PendingReceiptBatch>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PendingReceiptBatch> findPendingReceiptBatches(PendingReceiptBatchStore store, PendingReceiptBatchQuery query) {
        return query.apply(store.list());
    }
}
