package com.acme.finance.cashmgmt.forecast.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ForecastReservationStores {
    private ForecastReservationStores() {}

    public static ForecastReservationStore newMemoryForecastReservationStore() {
        return new MemoryForecastReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static ForecastReservationStore newCachedForecastReservationStore(ForecastReservationStore inner, int ttl, Clock clock) {
        return new CachedForecastReservationStore(
                inner,
                Caches.<ForecastReservation>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ForecastReservation> findForecastReservations(ForecastReservationStore store, ForecastReservationQuery query) {
        return query.apply(store.list());
    }
}
