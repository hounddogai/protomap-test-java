package com.acme.finance.spendctl.receipt.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReceiptBatchStores {
    private ReceiptBatchStores() {}

    public static ReceiptBatchStore newMemoryReceiptBatchStore() {
        return new MemoryReceiptBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReceiptBatchStore newCachedReceiptBatchStore(ReceiptBatchStore inner, int ttl, Clock clock) {
        return new CachedReceiptBatchStore(inner, Caches.<ReceiptBatch>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ReceiptBatch> findReceiptBatches(ReceiptBatchStore store, ReceiptBatchQuery query) {
        return query.apply(store.list());
    }
}
