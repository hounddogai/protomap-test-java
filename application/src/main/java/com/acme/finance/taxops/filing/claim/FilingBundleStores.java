package com.acme.finance.taxops.filing.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingBundleStores {
    private FilingBundleStores() {}

    public static FilingBundleStore newMemoryFilingBundleStore() {
        return new MemoryFilingBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingBundleStore newCachedFilingBundleStore(FilingBundleStore inner, int ttl, Clock clock) {
        return new CachedFilingBundleStore(inner, Caches.<FilingBundle>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<FilingBundle> findFilingBundles(FilingBundleStore store, FilingBundleQuery query) {
        return query.apply(store.list());
    }
}
