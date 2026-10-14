package com.acme.finance.taxops.filing.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyFilingThresholdStores {
    private LegacyFilingThresholdStores() {}

    public static LegacyFilingThresholdStore newMemoryLegacyFilingThresholdStore() {
        return new MemoryLegacyFilingThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyFilingThresholdStore newCachedLegacyFilingThresholdStore(LegacyFilingThresholdStore inner, int ttl, Clock clock) {
        return new CachedLegacyFilingThresholdStore(
                inner,
                Caches.<LegacyFilingThreshold>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<LegacyFilingThreshold> findLegacyFilingThresholds(LegacyFilingThresholdStore store, LegacyFilingThresholdQuery query) {
        return query.apply(store.list());
    }
}
