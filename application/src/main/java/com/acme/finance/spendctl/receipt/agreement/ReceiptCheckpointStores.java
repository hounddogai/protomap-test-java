package com.acme.finance.spendctl.receipt.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReceiptCheckpointStores {
    private ReceiptCheckpointStores() {}

    public static ReceiptCheckpointStore newMemoryReceiptCheckpointStore() {
        return new MemoryReceiptCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReceiptCheckpointStore newCachedReceiptCheckpointStore(ReceiptCheckpointStore inner, int ttl, Clock clock) {
        return new CachedReceiptCheckpointStore(inner, Caches.<ReceiptCheckpoint>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ReceiptCheckpoint> findReceiptCheckpoints(ReceiptCheckpointStore store, ReceiptCheckpointQuery query) {
        return query.apply(store.list());
    }
}
