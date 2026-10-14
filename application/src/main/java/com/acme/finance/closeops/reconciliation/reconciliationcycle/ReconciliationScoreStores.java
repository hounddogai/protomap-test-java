package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReconciliationScoreStores {
    private ReconciliationScoreStores() {}

    public static ReconciliationScoreStore newMemoryReconciliationScoreStore() {
        return new MemoryReconciliationScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReconciliationScoreStore newCachedReconciliationScoreStore(ReconciliationScoreStore inner, int ttl, Clock clock) {
        return new CachedReconciliationScoreStore(
                inner,
                Caches.<ReconciliationScore>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ReconciliationScore> findReconciliationScores(ReconciliationScoreStore store, ReconciliationScoreQuery query) {
        return query.apply(store.list());
    }
}
