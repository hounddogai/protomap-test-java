package com.acme.finance.investor.allocation.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationReservationStores {
    private AllocationReservationStores() {}

    public static AllocationReservationStore newMemoryAllocationReservationStore() {
        return new MemoryAllocationReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationReservationStore newCachedAllocationReservationStore(AllocationReservationStore inner, int ttl, Clock clock) {
        return new CachedAllocationReservationStore(
                inner,
                Caches.<AllocationReservation>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<AllocationReservation> findAllocationReservations(AllocationReservationStore store, AllocationReservationQuery query) {
        return query.apply(store.list());
    }
}
