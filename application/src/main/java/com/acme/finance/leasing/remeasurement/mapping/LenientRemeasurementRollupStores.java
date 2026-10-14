package com.acme.finance.leasing.remeasurement.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientRemeasurementRollupStores {
    private LenientRemeasurementRollupStores() {}

    public static LenientRemeasurementRollupStore newMemoryLenientRemeasurementRollupStore() {
        return new MemoryLenientRemeasurementRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientRemeasurementRollupStore newCachedLenientRemeasurementRollupStore(LenientRemeasurementRollupStore inner, int ttl, Clock clock) {
        return new CachedLenientRemeasurementRollupStore(
                inner,
                Caches.<LenientRemeasurementRollup>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<LenientRemeasurementRollup> findLenientRemeasurementRollups(LenientRemeasurementRollupStore store, LenientRemeasurementRollupQuery query) {
        return query.apply(store.list());
    }
}
