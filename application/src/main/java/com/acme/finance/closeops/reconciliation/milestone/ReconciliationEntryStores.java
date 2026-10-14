package com.acme.finance.closeops.reconciliation.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReconciliationEntryStores {
    private ReconciliationEntryStores() {}

    public static ReconciliationEntryStore newMemoryReconciliationEntryStore() {
        return new MemoryReconciliationEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReconciliationEntryStore newCachedReconciliationEntryStore(ReconciliationEntryStore inner, int ttl, Clock clock) {
        return new CachedReconciliationEntryStore(
                inner,
                Caches.<ReconciliationEntry>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ReconciliationEntry> findReconciliationEntries(ReconciliationEntryStore store, ReconciliationEntryQuery query) {
        return query.apply(store.list());
    }
}
