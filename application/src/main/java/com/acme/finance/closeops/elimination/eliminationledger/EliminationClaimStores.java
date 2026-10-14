package com.acme.finance.closeops.elimination.eliminationledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class EliminationClaimStores {
    private EliminationClaimStores() {}

    public static EliminationClaimStore newMemoryEliminationClaimStore() {
        return new MemoryEliminationClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static EliminationClaimStore newCachedEliminationClaimStore(EliminationClaimStore inner, int ttl, Clock clock) {
        return new CachedEliminationClaimStore(inner, Caches.<EliminationClaim>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<EliminationClaim> findEliminationClaims(EliminationClaimStore store, EliminationClaimQuery query) {
        return query.apply(store.list());
    }
}
