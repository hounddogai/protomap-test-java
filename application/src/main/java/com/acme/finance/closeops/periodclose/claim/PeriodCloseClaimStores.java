package com.acme.finance.closeops.periodclose.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PeriodCloseClaimStores {
    private PeriodCloseClaimStores() {}

    public static PeriodCloseClaimStore newMemoryPeriodCloseClaimStore() {
        return new MemoryPeriodCloseClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static PeriodCloseClaimStore newCachedPeriodCloseClaimStore(PeriodCloseClaimStore inner, int ttl, Clock clock) {
        return new CachedPeriodCloseClaimStore(inner, Caches.<PeriodCloseClaim>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<PeriodCloseClaim> findPeriodCloseClaims(PeriodCloseClaimStore store, PeriodCloseClaimQuery query) {
        return query.apply(store.list());
    }
}
