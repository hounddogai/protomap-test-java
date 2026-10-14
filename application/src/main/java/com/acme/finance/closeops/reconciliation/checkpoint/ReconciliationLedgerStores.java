package com.acme.finance.closeops.reconciliation.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReconciliationLedgerStores {
    private ReconciliationLedgerStores() {}

    public static ReconciliationLedgerStore newMemoryReconciliationLedgerStore() {
        return new MemoryReconciliationLedgerStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReconciliationLedgerStore newCachedReconciliationLedgerStore(ReconciliationLedgerStore inner, int ttl, Clock clock) {
        return new CachedReconciliationLedgerStore(
                inner,
                Caches.<ReconciliationLedger>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ReconciliationLedger> findReconciliationLedgers(ReconciliationLedgerStore store, ReconciliationLedgerQuery query) {
        return query.apply(store.list());
    }
}
