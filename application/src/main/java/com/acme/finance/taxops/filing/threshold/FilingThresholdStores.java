package com.acme.finance.taxops.filing.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingThresholdStores {
    private FilingThresholdStores() {}

    public static FilingThresholdStore newMemoryFilingThresholdStore() {
        return new MemoryFilingThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingThresholdStore newCachedFilingThresholdStore(FilingThresholdStore inner, int ttl, Clock clock) {
        return new CachedFilingThresholdStore(inner, Caches.<FilingThreshold>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<FilingThreshold> findFilingThresholds(FilingThresholdStore store, FilingThresholdQuery query) {
        return query.apply(store.list());
    }
}
