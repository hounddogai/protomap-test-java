package com.acme.finance.cashmgmt.forecast.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalForecastReservationStores {
    private GlobalForecastReservationStores() {}

    public static GlobalForecastReservationStore newMemoryGlobalForecastReservationStore() {
        return new MemoryGlobalForecastReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalForecastReservationStore newCachedGlobalForecastReservationStore(GlobalForecastReservationStore inner, int ttl, Clock clock) {
        return new CachedGlobalForecastReservationStore(
                inner,
                Caches.<GlobalForecastReservation>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<GlobalForecastReservation> findGlobalForecastReservations(GlobalForecastReservationStore store, GlobalForecastReservationQuery query) {
        return query.apply(store.list());
    }
}
