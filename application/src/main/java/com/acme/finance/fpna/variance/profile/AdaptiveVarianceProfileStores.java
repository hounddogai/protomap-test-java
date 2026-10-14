package com.acme.finance.fpna.variance.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveVarianceProfileStores {
    private AdaptiveVarianceProfileStores() {}

    public static AdaptiveVarianceProfileStore newMemoryAdaptiveVarianceProfileStore() {
        return new MemoryAdaptiveVarianceProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveVarianceProfileStore newCachedAdaptiveVarianceProfileStore(AdaptiveVarianceProfileStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveVarianceProfileStore(
                inner,
                Caches.<AdaptiveVarianceProfile>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveVarianceProfile> findAdaptiveVarianceProfiles(AdaptiveVarianceProfileStore store, AdaptiveVarianceProfileQuery query) {
        return query.apply(store.list());
    }
}
