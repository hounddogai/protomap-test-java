package com.acme.finance.closeops.accrual.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingAccrualClaimStores {
    private RollingAccrualClaimStores() {}

    public static RollingAccrualClaimStore newMemoryRollingAccrualClaimStore() {
        return new MemoryRollingAccrualClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingAccrualClaimStore newCachedRollingAccrualClaimStore(RollingAccrualClaimStore inner, int ttl, Clock clock) {
        return new CachedRollingAccrualClaimStore(inner, Caches.<RollingAccrualClaim>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<RollingAccrualClaim> findRollingAccrualClaims(RollingAccrualClaimStore store, RollingAccrualClaimQuery query) {
        return query.apply(store.list());
    }
}
