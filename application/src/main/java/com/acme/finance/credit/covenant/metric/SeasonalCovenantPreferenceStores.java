package com.acme.finance.credit.covenant.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalCovenantPreferenceStores {
    private SeasonalCovenantPreferenceStores() {}

    public static SeasonalCovenantPreferenceStore newMemorySeasonalCovenantPreferenceStore() {
        return new MemorySeasonalCovenantPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalCovenantPreferenceStore newCachedSeasonalCovenantPreferenceStore(SeasonalCovenantPreferenceStore inner, int ttl, Clock clock) {
        return new CachedSeasonalCovenantPreferenceStore(
                inner,
                Caches.<SeasonalCovenantPreference>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalCovenantPreference> findSeasonalCovenantPreferences(SeasonalCovenantPreferenceStore store, SeasonalCovenantPreferenceQuery query) {
        return query.apply(store.list());
    }
}
