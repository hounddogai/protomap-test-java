package com.acme.finance.investor.capitalcall.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalCapitalCallRequestStores {
    private SeasonalCapitalCallRequestStores() {}

    public static SeasonalCapitalCallRequestStore newMemorySeasonalCapitalCallRequestStore() {
        return new MemorySeasonalCapitalCallRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalCapitalCallRequestStore newCachedSeasonalCapitalCallRequestStore(SeasonalCapitalCallRequestStore inner, int ttl, Clock clock) {
        return new CachedSeasonalCapitalCallRequestStore(
                inner,
                Caches.<SeasonalCapitalCallRequest>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalCapitalCallRequest> findSeasonalCapitalCallRequests(SeasonalCapitalCallRequestStore store, SeasonalCapitalCallRequestQuery query) {
        return query.apply(store.list());
    }
}
