package com.acme.finance.regreport.filing.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingFilingReservationStores {
    private PendingFilingReservationStores() {}

    public static PendingFilingReservationStore newMemoryPendingFilingReservationStore() {
        return new MemoryPendingFilingReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingFilingReservationStore newCachedPendingFilingReservationStore(PendingFilingReservationStore inner, int ttl, Clock clock) {
        return new CachedPendingFilingReservationStore(
                inner,
                Caches.<PendingFilingReservation>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PendingFilingReservation> findPendingFilingReservations(PendingFilingReservationStore store, PendingFilingReservationQuery query) {
        return query.apply(store.list());
    }
}
