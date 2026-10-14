package com.acme.finance.closeops.accrual.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AccrualReservationStores {
    private AccrualReservationStores() {}

    public static AccrualReservationStore newMemoryAccrualReservationStore() {
        return new MemoryAccrualReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static AccrualReservationStore newCachedAccrualReservationStore(AccrualReservationStore inner, int ttl, Clock clock) {
        return new CachedAccrualReservationStore(inner, Caches.<AccrualReservation>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<AccrualReservation> findAccrualReservations(AccrualReservationStore store, AccrualReservationQuery query) {
        return query.apply(store.list());
    }
}
