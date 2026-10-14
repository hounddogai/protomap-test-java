package com.acme.finance.investor.distribution.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DistributionPreferenceStores {
    private DistributionPreferenceStores() {}

    public static DistributionPreferenceStore newMemoryDistributionPreferenceStore() {
        return new MemoryDistributionPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static DistributionPreferenceStore newCachedDistributionPreferenceStore(DistributionPreferenceStore inner, int ttl, Clock clock) {
        return new CachedDistributionPreferenceStore(
                inner,
                Caches.<DistributionPreference>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<DistributionPreference> findDistributionPreferences(DistributionPreferenceStore store, DistributionPreferenceQuery query) {
        return query.apply(store.list());
    }
}
