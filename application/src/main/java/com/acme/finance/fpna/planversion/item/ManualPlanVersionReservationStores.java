package com.acme.finance.fpna.planversion.item;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualPlanVersionReservationStores {
    private ManualPlanVersionReservationStores() {}

    public static ManualPlanVersionReservationStore newMemoryManualPlanVersionReservationStore() {
        return new MemoryManualPlanVersionReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualPlanVersionReservationStore newCachedManualPlanVersionReservationStore(ManualPlanVersionReservationStore inner, int ttl, Clock clock) {
        return new CachedManualPlanVersionReservationStore(
                inner,
                Caches.<ManualPlanVersionReservation>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ManualPlanVersionReservation> findManualPlanVersionReservations(ManualPlanVersionReservationStore store, ManualPlanVersionReservationQuery query) {
        return query.apply(store.list());
    }
}
