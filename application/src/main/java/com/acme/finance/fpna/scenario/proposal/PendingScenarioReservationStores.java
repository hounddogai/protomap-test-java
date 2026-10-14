package com.acme.finance.fpna.scenario.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingScenarioReservationStores {
    private PendingScenarioReservationStores() {}

    public static PendingScenarioReservationStore newMemoryPendingScenarioReservationStore() {
        return new MemoryPendingScenarioReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingScenarioReservationStore newCachedPendingScenarioReservationStore(PendingScenarioReservationStore inner, int ttl, Clock clock) {
        return new CachedPendingScenarioReservationStore(
                inner,
                Caches.<PendingScenarioReservation>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PendingScenarioReservation> findPendingScenarioReservations(PendingScenarioReservationStore store, PendingScenarioReservationQuery query) {
        return query.apply(store.list());
    }
}
