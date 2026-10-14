package com.acme.finance.closeops.consolidation.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledConsolidationReservationStores {
    private ScheduledConsolidationReservationStores() {}

    public static ScheduledConsolidationReservationStore newMemoryScheduledConsolidationReservationStore() {
        return new MemoryScheduledConsolidationReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledConsolidationReservationStore newCachedScheduledConsolidationReservationStore(ScheduledConsolidationReservationStore inner, int ttl, Clock clock) {
        return new CachedScheduledConsolidationReservationStore(
                inner,
                Caches.<ScheduledConsolidationReservation>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledConsolidationReservation> findScheduledConsolidationReservations(ScheduledConsolidationReservationStore store, ScheduledConsolidationReservationQuery query) {
        return query.apply(store.list());
    }
}
