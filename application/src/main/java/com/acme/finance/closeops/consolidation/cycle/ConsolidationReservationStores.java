package com.acme.finance.closeops.consolidation.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ConsolidationReservationStores {
    private ConsolidationReservationStores() {}

    public static ConsolidationReservationStore newMemoryConsolidationReservationStore() {
        return new MemoryConsolidationReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static ConsolidationReservationStore newCachedConsolidationReservationStore(ConsolidationReservationStore inner, int ttl, Clock clock) {
        return new CachedConsolidationReservationStore(
                inner,
                Caches.<ConsolidationReservation>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ConsolidationReservation> findConsolidationReservations(ConsolidationReservationStore store, ConsolidationReservationQuery query) {
        return query.apply(store.list());
    }
}
