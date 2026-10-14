package com.acme.finance.cashmgmt.forecast.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientForecastReservationStores {
    private LenientForecastReservationStores() {}

    public static LenientForecastReservationStore newMemoryLenientForecastReservationStore() {
        return new MemoryLenientForecastReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientForecastReservationStore newCachedLenientForecastReservationStore(LenientForecastReservationStore inner, int ttl, Clock clock) {
        return new CachedLenientForecastReservationStore(
                inner,
                Caches.<LenientForecastReservation>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<LenientForecastReservation> findLenientForecastReservations(LenientForecastReservationStore store, LenientForecastReservationQuery query) {
        return query.apply(store.list());
    }
}
