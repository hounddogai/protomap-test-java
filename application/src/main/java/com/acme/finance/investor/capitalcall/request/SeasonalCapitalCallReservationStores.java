package com.acme.finance.investor.capitalcall.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalCapitalCallReservationStores {
    private SeasonalCapitalCallReservationStores() {}

    public static SeasonalCapitalCallReservationStore newMemorySeasonalCapitalCallReservationStore() {
        return new MemorySeasonalCapitalCallReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalCapitalCallReservationStore newCachedSeasonalCapitalCallReservationStore(SeasonalCapitalCallReservationStore inner, int ttl, Clock clock) {
        return new CachedSeasonalCapitalCallReservationStore(
                inner,
                Caches.<SeasonalCapitalCallReservation>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalCapitalCallReservation> findSeasonalCapitalCallReservations(SeasonalCapitalCallReservationStore store, SeasonalCapitalCallReservationQuery query) {
        return query.apply(store.list());
    }
}
