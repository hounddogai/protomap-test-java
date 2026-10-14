package com.acme.finance.closeops.reconciliation.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveReconciliationReservationStores {
    private AdaptiveReconciliationReservationStores() {}

    public static AdaptiveReconciliationReservationStore newMemoryAdaptiveReconciliationReservationStore() {
        return new MemoryAdaptiveReconciliationReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveReconciliationReservationStore newCachedAdaptiveReconciliationReservationStore(AdaptiveReconciliationReservationStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveReconciliationReservationStore(
                inner,
                Caches.<AdaptiveReconciliationReservation>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveReconciliationReservation> findAdaptiveReconciliationReservations(AdaptiveReconciliationReservationStore store, AdaptiveReconciliationReservationQuery query) {
        return query.apply(store.list());
    }
}
