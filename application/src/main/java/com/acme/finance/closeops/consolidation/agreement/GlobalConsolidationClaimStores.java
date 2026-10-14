package com.acme.finance.closeops.consolidation.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalConsolidationClaimStores {
    private GlobalConsolidationClaimStores() {}

    public static GlobalConsolidationClaimStore newMemoryGlobalConsolidationClaimStore() {
        return new MemoryGlobalConsolidationClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalConsolidationClaimStore newCachedGlobalConsolidationClaimStore(GlobalConsolidationClaimStore inner, int ttl, Clock clock) {
        return new CachedGlobalConsolidationClaimStore(
                inner,
                Caches.<GlobalConsolidationClaim>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<GlobalConsolidationClaim> findGlobalConsolidationClaims(GlobalConsolidationClaimStore store, GlobalConsolidationClaimQuery query) {
        return query.apply(store.list());
    }
}
