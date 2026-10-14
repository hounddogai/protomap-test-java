package com.acme.finance.closeops.periodclose.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingPeriodCloseClaimStores {
    private PendingPeriodCloseClaimStores() {}

    public static PendingPeriodCloseClaimStore newMemoryPendingPeriodCloseClaimStore() {
        return new MemoryPendingPeriodCloseClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingPeriodCloseClaimStore newCachedPendingPeriodCloseClaimStore(PendingPeriodCloseClaimStore inner, int ttl, Clock clock) {
        return new CachedPendingPeriodCloseClaimStore(
                inner,
                Caches.<PendingPeriodCloseClaim>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PendingPeriodCloseClaim> findPendingPeriodCloseClaims(PendingPeriodCloseClaimStore store, PendingPeriodCloseClaimQuery query) {
        return query.apply(store.list());
    }
}
