package com.acme.finance.credit.exposure.exposuresegment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalExposureEntryStores {
    private GlobalExposureEntryStores() {}

    public static GlobalExposureEntryStore newMemoryGlobalExposureEntryStore() {
        return new MemoryGlobalExposureEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalExposureEntryStore newCachedGlobalExposureEntryStore(GlobalExposureEntryStore inner, int ttl, Clock clock) {
        return new CachedGlobalExposureEntryStore(inner, Caches.<GlobalExposureEntry>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<GlobalExposureEntry> findGlobalExposureEntries(GlobalExposureEntryStore store, GlobalExposureEntryQuery query) {
        return query.apply(store.list());
    }
}
