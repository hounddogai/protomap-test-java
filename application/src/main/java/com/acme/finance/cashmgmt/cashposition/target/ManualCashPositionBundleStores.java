package com.acme.finance.cashmgmt.cashposition.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualCashPositionBundleStores {
    private ManualCashPositionBundleStores() {}

    public static ManualCashPositionBundleStore newMemoryManualCashPositionBundleStore() {
        return new MemoryManualCashPositionBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualCashPositionBundleStore newCachedManualCashPositionBundleStore(ManualCashPositionBundleStore inner, int ttl, Clock clock) {
        return new CachedManualCashPositionBundleStore(
                inner,
                Caches.<ManualCashPositionBundle>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ManualCashPositionBundle> findManualCashPositionBundles(ManualCashPositionBundleStore store, ManualCashPositionBundleQuery query) {
        return query.apply(store.list());
    }
}
