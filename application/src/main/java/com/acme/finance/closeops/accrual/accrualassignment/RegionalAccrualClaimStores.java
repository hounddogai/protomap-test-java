package com.acme.finance.closeops.accrual.accrualassignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalAccrualClaimStores {
    private RegionalAccrualClaimStores() {}

    public static RegionalAccrualClaimStore newMemoryRegionalAccrualClaimStore() {
        return new MemoryRegionalAccrualClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalAccrualClaimStore newCachedRegionalAccrualClaimStore(RegionalAccrualClaimStore inner, int ttl, Clock clock) {
        return new CachedRegionalAccrualClaimStore(
                inner,
                Caches.<RegionalAccrualClaim>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<RegionalAccrualClaim> findRegionalAccrualClaims(RegionalAccrualClaimStore store, RegionalAccrualClaimQuery query) {
        return query.apply(store.list());
    }
}
