package com.acme.finance.leasing.lease.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LeaseReservationStores {
    private LeaseReservationStores() {}

    public static LeaseReservationStore newMemoryLeaseReservationStore() {
        return new MemoryLeaseReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static LeaseReservationStore newCachedLeaseReservationStore(LeaseReservationStore inner, int ttl, Clock clock) {
        return new CachedLeaseReservationStore(inner, Caches.<LeaseReservation>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<LeaseReservation> findLeaseReservations(LeaseReservationStore store, LeaseReservationQuery query) {
        return query.apply(store.list());
    }
}
