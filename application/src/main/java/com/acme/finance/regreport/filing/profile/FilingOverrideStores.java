package com.acme.finance.regreport.filing.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingOverrideStores {
    private FilingOverrideStores() {}

    public static FilingOverrideStore newMemoryFilingOverrideStore() {
        return new MemoryFilingOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingOverrideStore newCachedFilingOverrideStore(FilingOverrideStore inner, int ttl, Clock clock) {
        return new CachedFilingOverrideStore(inner, Caches.<FilingOverride>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<FilingOverride> findFilingOverrides(FilingOverrideStore store, FilingOverrideQuery query) {
        return query.apply(store.list());
    }
}
