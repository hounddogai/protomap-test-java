package com.acme.finance.closeops.consolidation.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ConsolidationClaimStores {
    private ConsolidationClaimStores() {}

    public static ConsolidationClaimStore newMemoryConsolidationClaimStore() {
        return new MemoryConsolidationClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static ConsolidationClaimStore newCachedConsolidationClaimStore(ConsolidationClaimStore inner, int ttl, Clock clock) {
        return new CachedConsolidationClaimStore(inner, Caches.<ConsolidationClaim>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ConsolidationClaim> findConsolidationClaims(ConsolidationClaimStore store, ConsolidationClaimQuery query) {
        return query.apply(store.list());
    }
}
