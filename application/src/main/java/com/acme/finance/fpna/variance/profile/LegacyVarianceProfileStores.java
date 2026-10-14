package com.acme.finance.fpna.variance.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyVarianceProfileStores {
    private LegacyVarianceProfileStores() {}

    public static LegacyVarianceProfileStore newMemoryLegacyVarianceProfileStore() {
        return new MemoryLegacyVarianceProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyVarianceProfileStore newCachedLegacyVarianceProfileStore(LegacyVarianceProfileStore inner, int ttl, Clock clock) {
        return new CachedLegacyVarianceProfileStore(
                inner,
                Caches.<LegacyVarianceProfile>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<LegacyVarianceProfile> findLegacyVarianceProfiles(LegacyVarianceProfileStore store, LegacyVarianceProfileQuery query) {
        return query.apply(store.list());
    }
}
