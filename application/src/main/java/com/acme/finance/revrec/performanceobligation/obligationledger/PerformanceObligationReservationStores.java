package com.acme.finance.revrec.performanceobligation.obligationledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PerformanceObligationReservationStores {
    private PerformanceObligationReservationStores() {}

    public static PerformanceObligationReservationStore newMemoryPerformanceObligationReservationStore() {
        return new MemoryPerformanceObligationReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static PerformanceObligationReservationStore newCachedPerformanceObligationReservationStore(PerformanceObligationReservationStore inner, int ttl, Clock clock) {
        return new CachedPerformanceObligationReservationStore(
                inner,
                Caches.<PerformanceObligationReservation>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PerformanceObligationReservation> findPerformanceObligationReservations(PerformanceObligationReservationStore store, PerformanceObligationReservationQuery query) {
        return query.apply(store.list());
    }
}
