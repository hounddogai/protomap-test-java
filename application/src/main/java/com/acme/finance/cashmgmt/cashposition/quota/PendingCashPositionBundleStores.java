package com.acme.finance.cashmgmt.cashposition.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingCashPositionBundleStores {
    private PendingCashPositionBundleStores() {}

    public static PendingCashPositionBundleStore newMemoryPendingCashPositionBundleStore() {
        return new MemoryPendingCashPositionBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingCashPositionBundleStore newCachedPendingCashPositionBundleStore(PendingCashPositionBundleStore inner, int ttl, Clock clock) {
        return new CachedPendingCashPositionBundleStore(
                inner,
                Caches.<PendingCashPositionBundle>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PendingCashPositionBundle> findPendingCashPositionBundles(PendingCashPositionBundleStore store, PendingCashPositionBundleQuery query) {
        return query.apply(store.list());
    }
}
