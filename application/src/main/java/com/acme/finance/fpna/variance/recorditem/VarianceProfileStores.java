package com.acme.finance.fpna.variance.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VarianceProfileStores {
    private VarianceProfileStores() {}

    public static VarianceProfileStore newMemoryVarianceProfileStore() {
        return new MemoryVarianceProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static VarianceProfileStore newCachedVarianceProfileStore(VarianceProfileStore inner, int ttl, Clock clock) {
        return new CachedVarianceProfileStore(inner, Caches.<VarianceProfile>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<VarianceProfile> findVarianceProfiles(VarianceProfileStore store, VarianceProfileQuery query) {
        return query.apply(store.list());
    }
}
