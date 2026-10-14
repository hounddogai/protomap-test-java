package com.acme.finance.spendctl.receipt.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultReceiptCycleStores {
    private DefaultReceiptCycleStores() {}

    public static DefaultReceiptCycleStore newMemoryDefaultReceiptCycleStore() {
        return new MemoryDefaultReceiptCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultReceiptCycleStore newCachedDefaultReceiptCycleStore(DefaultReceiptCycleStore inner, int ttl, Clock clock) {
        return new CachedDefaultReceiptCycleStore(inner, Caches.<DefaultReceiptCycle>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<DefaultReceiptCycle> findDefaultReceiptCycles(DefaultReceiptCycleStore store, DefaultReceiptCycleQuery query) {
        return query.apply(store.list());
    }
}
