package com.acme.finance.closeops.accrual.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AccrualClaimStores {
    private AccrualClaimStores() {}

    public static AccrualClaimStore newMemoryAccrualClaimStore() {
        return new MemoryAccrualClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static AccrualClaimStore newCachedAccrualClaimStore(AccrualClaimStore inner, int ttl, Clock clock) {
        return new CachedAccrualClaimStore(inner, Caches.<AccrualClaim>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<AccrualClaim> findAccrualClaims(AccrualClaimStore store, AccrualClaimQuery query) {
        return query.apply(store.list());
    }
}
