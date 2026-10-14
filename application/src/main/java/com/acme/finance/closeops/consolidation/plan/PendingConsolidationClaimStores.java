package com.acme.finance.closeops.consolidation.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingConsolidationClaimStores {
    private PendingConsolidationClaimStores() {}

    public static PendingConsolidationClaimStore newMemoryPendingConsolidationClaimStore() {
        return new MemoryPendingConsolidationClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingConsolidationClaimStore newCachedPendingConsolidationClaimStore(PendingConsolidationClaimStore inner, int ttl, Clock clock) {
        return new CachedPendingConsolidationClaimStore(
                inner,
                Caches.<PendingConsolidationClaim>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PendingConsolidationClaim> findPendingConsolidationClaims(PendingConsolidationClaimStore store, PendingConsolidationClaimQuery query) {
        return query.apply(store.list());
    }
}
