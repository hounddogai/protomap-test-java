package com.acme.finance.credit.covenant.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalCovenantReservationStores {
    private GlobalCovenantReservationStores() {}

    public static GlobalCovenantReservationStore newMemoryGlobalCovenantReservationStore() {
        return new MemoryGlobalCovenantReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalCovenantReservationStore newCachedGlobalCovenantReservationStore(GlobalCovenantReservationStore inner, int ttl, Clock clock) {
        return new CachedGlobalCovenantReservationStore(
                inner,
                Caches.<GlobalCovenantReservation>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<GlobalCovenantReservation> findGlobalCovenantReservations(GlobalCovenantReservationStore store, GlobalCovenantReservationQuery query) {
        return query.apply(store.list());
    }
}
