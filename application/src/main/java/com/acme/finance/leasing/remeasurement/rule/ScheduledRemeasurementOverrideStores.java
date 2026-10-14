package com.acme.finance.leasing.remeasurement.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledRemeasurementOverrideStores {
    private ScheduledRemeasurementOverrideStores() {}

    public static ScheduledRemeasurementOverrideStore newMemoryScheduledRemeasurementOverrideStore() {
        return new MemoryScheduledRemeasurementOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledRemeasurementOverrideStore newCachedScheduledRemeasurementOverrideStore(ScheduledRemeasurementOverrideStore inner, int ttl, Clock clock) {
        return new CachedScheduledRemeasurementOverrideStore(
                inner,
                Caches.<ScheduledRemeasurementOverride>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledRemeasurementOverride> findScheduledRemeasurementOverrides(ScheduledRemeasurementOverrideStore store, ScheduledRemeasurementOverrideQuery query) {
        return query.apply(store.list());
    }
}
