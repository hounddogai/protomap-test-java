package com.acme.finance.regreport.statutoryreturn.returngroup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalStatutoryReturnGroupStores {
    private SeasonalStatutoryReturnGroupStores() {}

    public static SeasonalStatutoryReturnGroupStore newMemorySeasonalStatutoryReturnGroupStore() {
        return new MemorySeasonalStatutoryReturnGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalStatutoryReturnGroupStore newCachedSeasonalStatutoryReturnGroupStore(SeasonalStatutoryReturnGroupStore inner, int ttl, Clock clock) {
        return new CachedSeasonalStatutoryReturnGroupStore(
                inner,
                Caches.<SeasonalStatutoryReturnGroup>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalStatutoryReturnGroup> findSeasonalStatutoryReturnGroups(SeasonalStatutoryReturnGroupStore store, SeasonalStatutoryReturnGroupQuery query) {
        return query.apply(store.list());
    }
}
