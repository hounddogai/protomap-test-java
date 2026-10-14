package com.acme.finance.spendctl.receipt.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReceiptCycleStores {
    private ReceiptCycleStores() {}

    public static ReceiptCycleStore newMemoryReceiptCycleStore() {
        return new MemoryReceiptCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReceiptCycleStore newCachedReceiptCycleStore(ReceiptCycleStore inner, int ttl, Clock clock) {
        return new CachedReceiptCycleStore(inner, Caches.<ReceiptCycle>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<ReceiptCycle> findReceiptCycles(ReceiptCycleStore store, ReceiptCycleQuery query) {
        return query.apply(store.list());
    }
}
