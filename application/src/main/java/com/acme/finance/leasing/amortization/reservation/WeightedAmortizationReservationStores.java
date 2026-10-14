package com.acme.finance.leasing.amortization.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedAmortizationReservationStores {
    private WeightedAmortizationReservationStores() {}

    public static WeightedAmortizationReservationStore newMemoryWeightedAmortizationReservationStore() {
        return new MemoryWeightedAmortizationReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedAmortizationReservationStore newCachedWeightedAmortizationReservationStore(WeightedAmortizationReservationStore inner, int ttl, Clock clock) {
        return new CachedWeightedAmortizationReservationStore(
                inner,
                Caches.<WeightedAmortizationReservation>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<WeightedAmortizationReservation> findWeightedAmortizationReservations(WeightedAmortizationReservationStore store, WeightedAmortizationReservationQuery query) {
        return query.apply(store.list());
    }
}
