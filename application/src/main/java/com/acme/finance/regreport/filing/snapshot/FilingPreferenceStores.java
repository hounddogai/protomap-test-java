package com.acme.finance.regreport.filing.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingPreferenceStores {
    private FilingPreferenceStores() {}

    public static FilingPreferenceStore newMemoryFilingPreferenceStore() {
        return new MemoryFilingPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingPreferenceStore newCachedFilingPreferenceStore(FilingPreferenceStore inner, int ttl, Clock clock) {
        return new CachedFilingPreferenceStore(inner, Caches.<FilingPreference>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<FilingPreference> findFilingPreferences(FilingPreferenceStore store, FilingPreferenceQuery query) {
        return query.apply(store.list());
    }
}
