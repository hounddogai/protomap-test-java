package com.acme.finance.taxops.filing.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingTierStores {
    private FilingTierStores() {}

    public static FilingTierStore newMemoryFilingTierStore() {
        return new MemoryFilingTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingTierStore newCachedFilingTierStore(FilingTierStore inner, int ttl, Clock clock) {
        return new CachedFilingTierStore(inner, Caches.<FilingTier>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<FilingTier> findFilingTiers(FilingTierStore store, FilingTierQuery query) {
        return query.apply(store.list());
    }
}
