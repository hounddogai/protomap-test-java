package com.acme.finance.regreport.statutoryreturn.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalStatutoryReturnRequestStores {
    private SeasonalStatutoryReturnRequestStores() {}

    public static SeasonalStatutoryReturnRequestStore newMemorySeasonalStatutoryReturnRequestStore() {
        return new MemorySeasonalStatutoryReturnRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalStatutoryReturnRequestStore newCachedSeasonalStatutoryReturnRequestStore(SeasonalStatutoryReturnRequestStore inner, int ttl, Clock clock) {
        return new CachedSeasonalStatutoryReturnRequestStore(
                inner,
                Caches.<SeasonalStatutoryReturnRequest>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalStatutoryReturnRequest> findSeasonalStatutoryReturnRequests(SeasonalStatutoryReturnRequestStore store, SeasonalStatutoryReturnRequestQuery query) {
        return query.apply(store.list());
    }
}
