package com.acme.finance.closeops.consolidation.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledConsolidationClaimStores {
    private ScheduledConsolidationClaimStores() {}

    public static ScheduledConsolidationClaimStore newMemoryScheduledConsolidationClaimStore() {
        return new MemoryScheduledConsolidationClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledConsolidationClaimStore newCachedScheduledConsolidationClaimStore(ScheduledConsolidationClaimStore inner, int ttl, Clock clock) {
        return new CachedScheduledConsolidationClaimStore(
                inner,
                Caches.<ScheduledConsolidationClaim>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledConsolidationClaim> findScheduledConsolidationClaims(ScheduledConsolidationClaimStore store, ScheduledConsolidationClaimQuery query) {
        return query.apply(store.list());
    }
}
