package com.acme.finance.closeops.accrual.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredAccrualClaimStores {
    private TieredAccrualClaimStores() {}

    public static TieredAccrualClaimStore newMemoryTieredAccrualClaimStore() {
        return new MemoryTieredAccrualClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredAccrualClaimStore newCachedTieredAccrualClaimStore(TieredAccrualClaimStore inner, int ttl, Clock clock) {
        return new CachedTieredAccrualClaimStore(inner, Caches.<TieredAccrualClaim>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<TieredAccrualClaim> findTieredAccrualClaims(TieredAccrualClaimStore store, TieredAccrualClaimQuery query) {
        return query.apply(store.list());
    }
}
