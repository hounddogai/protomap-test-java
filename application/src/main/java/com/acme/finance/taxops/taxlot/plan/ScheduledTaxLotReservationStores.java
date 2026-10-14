package com.acme.finance.taxops.taxlot.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledTaxLotReservationStores {
    private ScheduledTaxLotReservationStores() {}

    public static ScheduledTaxLotReservationStore newMemoryScheduledTaxLotReservationStore() {
        return new MemoryScheduledTaxLotReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledTaxLotReservationStore newCachedScheduledTaxLotReservationStore(ScheduledTaxLotReservationStore inner, int ttl, Clock clock) {
        return new CachedScheduledTaxLotReservationStore(
                inner,
                Caches.<ScheduledTaxLotReservation>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledTaxLotReservation> findScheduledTaxLotReservations(ScheduledTaxLotReservationStore store, ScheduledTaxLotReservationQuery query) {
        return query.apply(store.list());
    }
}
