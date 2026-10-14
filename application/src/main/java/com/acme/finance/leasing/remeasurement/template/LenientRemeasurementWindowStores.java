package com.acme.finance.leasing.remeasurement.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientRemeasurementWindowStores {
    private LenientRemeasurementWindowStores() {}

    public static LenientRemeasurementWindowStore newMemoryLenientRemeasurementWindowStore() {
        return new MemoryLenientRemeasurementWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientRemeasurementWindowStore newCachedLenientRemeasurementWindowStore(LenientRemeasurementWindowStore inner, int ttl, Clock clock) {
        return new CachedLenientRemeasurementWindowStore(
                inner,
                Caches.<LenientRemeasurementWindow>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<LenientRemeasurementWindow> findLenientRemeasurementWindows(LenientRemeasurementWindowStore store, LenientRemeasurementWindowQuery query) {
        return query.apply(store.list());
    }
}
