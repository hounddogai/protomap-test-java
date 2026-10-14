package com.acme.finance.credit.creditline.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedCreditLineManifestStores {
    private WeightedCreditLineManifestStores() {}

    public static WeightedCreditLineManifestStore newMemoryWeightedCreditLineManifestStore() {
        return new MemoryWeightedCreditLineManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedCreditLineManifestStore newCachedWeightedCreditLineManifestStore(WeightedCreditLineManifestStore inner, int ttl, Clock clock) {
        return new CachedWeightedCreditLineManifestStore(
                inner,
                Caches.<WeightedCreditLineManifest>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<WeightedCreditLineManifest> findWeightedCreditLineManifests(WeightedCreditLineManifestStore store, WeightedCreditLineManifestQuery query) {
        return query.apply(store.list());
    }
}
