package com.acme.finance.taxops.nexus.nexusdigest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedNexusDigestStores {
    private WeightedNexusDigestStores() {}

    public static WeightedNexusDigestStore newMemoryWeightedNexusDigestStore() {
        return new MemoryWeightedNexusDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedNexusDigestStore newCachedWeightedNexusDigestStore(WeightedNexusDigestStore inner, int ttl, Clock clock) {
        return new CachedWeightedNexusDigestStore(inner, Caches.<WeightedNexusDigest>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<WeightedNexusDigest> findWeightedNexusDigests(WeightedNexusDigestStore store, WeightedNexusDigestQuery query) {
        return query.apply(store.list());
    }
}
