package com.acme.finance.cashmgmt.forecast.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedForecastReservationStores {
    private WeightedForecastReservationStores() {}

    public static WeightedForecastReservationStore newMemoryWeightedForecastReservationStore() {
        return new MemoryWeightedForecastReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedForecastReservationStore newCachedWeightedForecastReservationStore(WeightedForecastReservationStore inner, int ttl, Clock clock) {
        return new CachedWeightedForecastReservationStore(
                inner,
                Caches.<WeightedForecastReservation>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<WeightedForecastReservation> findWeightedForecastReservations(WeightedForecastReservationStore store, WeightedForecastReservationQuery query) {
        return query.apply(store.list());
    }
}
