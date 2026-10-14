package com.acme.finance.fpna.planversion.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PlanVersionReservationStores {
    private PlanVersionReservationStores() {}

    public static PlanVersionReservationStore newMemoryPlanVersionReservationStore() {
        return new MemoryPlanVersionReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static PlanVersionReservationStore newCachedPlanVersionReservationStore(PlanVersionReservationStore inner, int ttl, Clock clock) {
        return new CachedPlanVersionReservationStore(
                inner,
                Caches.<PlanVersionReservation>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PlanVersionReservation> findPlanVersionReservations(PlanVersionReservationStore store, PlanVersionReservationQuery query) {
        return query.apply(store.list());
    }
}
