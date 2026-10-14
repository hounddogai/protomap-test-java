package com.acme.finance.closeops.periodclose.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualPeriodCloseClaimStores {
    private ManualPeriodCloseClaimStores() {}

    public static ManualPeriodCloseClaimStore newMemoryManualPeriodCloseClaimStore() {
        return new MemoryManualPeriodCloseClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualPeriodCloseClaimStore newCachedManualPeriodCloseClaimStore(ManualPeriodCloseClaimStore inner, int ttl, Clock clock) {
        return new CachedManualPeriodCloseClaimStore(
                inner,
                Caches.<ManualPeriodCloseClaim>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ManualPeriodCloseClaim> findManualPeriodCloseClaims(ManualPeriodCloseClaimStore store, ManualPeriodCloseClaimQuery query) {
        return query.apply(store.list());
    }
}
