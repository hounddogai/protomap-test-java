package com.acme.finance.taxops.filing.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultFilingThresholdStores {
    private DefaultFilingThresholdStores() {}

    public static DefaultFilingThresholdStore newMemoryDefaultFilingThresholdStore() {
        return new MemoryDefaultFilingThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultFilingThresholdStore newCachedDefaultFilingThresholdStore(DefaultFilingThresholdStore inner, int ttl, Clock clock) {
        return new CachedDefaultFilingThresholdStore(
                inner,
                Caches.<DefaultFilingThreshold>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<DefaultFilingThreshold> findDefaultFilingThresholds(DefaultFilingThresholdStore store, DefaultFilingThresholdQuery query) {
        return query.apply(store.list());
    }
}
