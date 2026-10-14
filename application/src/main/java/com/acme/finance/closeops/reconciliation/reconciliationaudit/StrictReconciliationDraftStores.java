package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictReconciliationDraftStores {
    private StrictReconciliationDraftStores() {}

    public static StrictReconciliationDraftStore newMemoryStrictReconciliationDraftStore() {
        return new MemoryStrictReconciliationDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictReconciliationDraftStore newCachedStrictReconciliationDraftStore(StrictReconciliationDraftStore inner, int ttl, Clock clock) {
        return new CachedStrictReconciliationDraftStore(
                inner,
                Caches.<StrictReconciliationDraft>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<StrictReconciliationDraft> findStrictReconciliationDrafts(StrictReconciliationDraftStore store, StrictReconciliationDraftQuery query) {
        return query.apply(store.list());
    }
}
