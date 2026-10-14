package com.acme.finance.closeops.periodclose.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualPeriodCloseTierStores {
    private ManualPeriodCloseTierStores() {}

    public static ManualPeriodCloseTierStore newMemoryManualPeriodCloseTierStore() {
        return new MemoryManualPeriodCloseTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualPeriodCloseTierStore newCachedManualPeriodCloseTierStore(ManualPeriodCloseTierStore inner, int ttl, Clock clock) {
        return new CachedManualPeriodCloseTierStore(
                inner,
                Caches.<ManualPeriodCloseTier>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ManualPeriodCloseTier> findManualPeriodCloseTiers(ManualPeriodCloseTierStore store, ManualPeriodCloseTierQuery query) {
        return query.apply(store.list());
    }
}
