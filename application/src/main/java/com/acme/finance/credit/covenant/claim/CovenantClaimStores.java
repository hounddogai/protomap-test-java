package com.acme.finance.credit.covenant.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CovenantClaimStores {
    private CovenantClaimStores() {}

    public static CovenantClaimStore newMemoryCovenantClaimStore() {
        return new MemoryCovenantClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static CovenantClaimStore newCachedCovenantClaimStore(CovenantClaimStore inner, int ttl, Clock clock) {
        return new CachedCovenantClaimStore(inner, Caches.<CovenantClaim>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<CovenantClaim> findCovenantClaims(CovenantClaimStore store, CovenantClaimQuery query) {
        return query.apply(store.list());
    }
}
