package com.acme.finance.taxops.withholding.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingWithholdingThresholdStores {
    private RollingWithholdingThresholdStores() {}

    public static RollingWithholdingThresholdStore newMemoryRollingWithholdingThresholdStore() {
        return new MemoryRollingWithholdingThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingWithholdingThresholdStore newCachedRollingWithholdingThresholdStore(RollingWithholdingThresholdStore inner, int ttl, Clock clock) {
        return new CachedRollingWithholdingThresholdStore(
                inner,
                Caches.<RollingWithholdingThreshold>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RollingWithholdingThreshold> findRollingWithholdingThresholds(RollingWithholdingThresholdStore store, RollingWithholdingThresholdQuery query) {
        return query.apply(store.list());
    }
}
