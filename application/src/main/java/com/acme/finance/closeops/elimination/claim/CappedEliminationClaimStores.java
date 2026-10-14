package com.acme.finance.closeops.elimination.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedEliminationClaimStores {
    private CappedEliminationClaimStores() {}

    public static CappedEliminationClaimStore newMemoryCappedEliminationClaimStore() {
        return new MemoryCappedEliminationClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedEliminationClaimStore newCachedCappedEliminationClaimStore(CappedEliminationClaimStore inner, int ttl, Clock clock) {
        return new CachedCappedEliminationClaimStore(
                inner,
                Caches.<CappedEliminationClaim>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<CappedEliminationClaim> findCappedEliminationClaims(CappedEliminationClaimStore store, CappedEliminationClaimQuery query) {
        return query.apply(store.list());
    }
}
