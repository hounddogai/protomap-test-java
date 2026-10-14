package com.acme.finance.taxops.provision.provisionsummary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalProvisionProfileStores {
    private SeasonalProvisionProfileStores() {}

    public static SeasonalProvisionProfileStore newMemorySeasonalProvisionProfileStore() {
        return new MemorySeasonalProvisionProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalProvisionProfileStore newCachedSeasonalProvisionProfileStore(SeasonalProvisionProfileStore inner, int ttl, Clock clock) {
        return new CachedSeasonalProvisionProfileStore(
                inner,
                Caches.<SeasonalProvisionProfile>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalProvisionProfile> findSeasonalProvisionProfiles(SeasonalProvisionProfileStore store, SeasonalProvisionProfileQuery query) {
        return query.apply(store.list());
    }
}
