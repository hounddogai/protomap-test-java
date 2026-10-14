package com.acme.finance.investor.distribution.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalDistributionProfileStores {
    private GlobalDistributionProfileStores() {}

    public static GlobalDistributionProfileStore newMemoryGlobalDistributionProfileStore() {
        return new MemoryGlobalDistributionProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalDistributionProfileStore newCachedGlobalDistributionProfileStore(GlobalDistributionProfileStore inner, int ttl, Clock clock) {
        return new CachedGlobalDistributionProfileStore(
                inner,
                Caches.<GlobalDistributionProfile>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<GlobalDistributionProfile> findGlobalDistributionProfiles(GlobalDistributionProfileStore store, GlobalDistributionProfileQuery query) {
        return query.apply(store.list());
    }
}
