package com.acme.finance.credit.exposure.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ExposureEntryStores {
    private ExposureEntryStores() {}

    public static ExposureEntryStore newMemoryExposureEntryStore() {
        return new MemoryExposureEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static ExposureEntryStore newCachedExposureEntryStore(ExposureEntryStore inner, int ttl, Clock clock) {
        return new CachedExposureEntryStore(inner, Caches.<ExposureEntry>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ExposureEntry> findExposureEntries(ExposureEntryStore store, ExposureEntryQuery query) {
        return query.apply(store.list());
    }
}
