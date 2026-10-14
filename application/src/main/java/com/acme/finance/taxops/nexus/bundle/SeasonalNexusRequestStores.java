package com.acme.finance.taxops.nexus.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalNexusRequestStores {
    private SeasonalNexusRequestStores() {}

    public static SeasonalNexusRequestStore newMemorySeasonalNexusRequestStore() {
        return new MemorySeasonalNexusRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalNexusRequestStore newCachedSeasonalNexusRequestStore(SeasonalNexusRequestStore inner, int ttl, Clock clock) {
        return new CachedSeasonalNexusRequestStore(
                inner,
                Caches.<SeasonalNexusRequest>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalNexusRequest> findSeasonalNexusRequests(SeasonalNexusRequestStore store, SeasonalNexusRequestQuery query) {
        return query.apply(store.list());
    }
}
