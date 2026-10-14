package com.acme.finance.credit.covenant.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CovenantReservationStores {
    private CovenantReservationStores() {}

    public static CovenantReservationStore newMemoryCovenantReservationStore() {
        return new MemoryCovenantReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static CovenantReservationStore newCachedCovenantReservationStore(CovenantReservationStore inner, int ttl, Clock clock) {
        return new CachedCovenantReservationStore(
                inner,
                Caches.<CovenantReservation>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<CovenantReservation> findCovenantReservations(CovenantReservationStore store, CovenantReservationQuery query) {
        return query.apply(store.list());
    }
}
