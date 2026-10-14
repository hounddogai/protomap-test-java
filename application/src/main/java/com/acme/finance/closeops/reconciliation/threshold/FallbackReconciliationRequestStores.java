package com.acme.finance.closeops.reconciliation.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackReconciliationRequestStores {
    private FallbackReconciliationRequestStores() {}

    public static FallbackReconciliationRequestStore newMemoryFallbackReconciliationRequestStore() {
        return new MemoryFallbackReconciliationRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackReconciliationRequestStore newCachedFallbackReconciliationRequestStore(FallbackReconciliationRequestStore inner, int ttl, Clock clock) {
        return new CachedFallbackReconciliationRequestStore(
                inner,
                Caches.<FallbackReconciliationRequest>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<FallbackReconciliationRequest> findFallbackReconciliationRequests(FallbackReconciliationRequestStore store, FallbackReconciliationRequestQuery query) {
        return query.apply(store.list());
    }
}
