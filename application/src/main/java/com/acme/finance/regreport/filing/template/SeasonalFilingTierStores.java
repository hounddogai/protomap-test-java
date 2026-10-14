package com.acme.finance.regreport.filing.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalFilingTierStores {
    private SeasonalFilingTierStores() {}

    public static SeasonalFilingTierStore newMemorySeasonalFilingTierStore() {
        return new MemorySeasonalFilingTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalFilingTierStore newCachedSeasonalFilingTierStore(SeasonalFilingTierStore inner, int ttl, Clock clock) {
        return new CachedSeasonalFilingTierStore(inner, Caches.<SeasonalFilingTier>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<SeasonalFilingTier> findSeasonalFilingTiers(SeasonalFilingTierStore store, SeasonalFilingTierQuery query) {
        return query.apply(store.list());
    }
}
