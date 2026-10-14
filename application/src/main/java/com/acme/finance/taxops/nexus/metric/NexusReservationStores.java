package com.acme.finance.taxops.nexus.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NexusReservationStores {
    private NexusReservationStores() {}

    public static NexusReservationStore newMemoryNexusReservationStore() {
        return new MemoryNexusReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static NexusReservationStore newCachedNexusReservationStore(NexusReservationStore inner, int ttl, Clock clock) {
        return new CachedNexusReservationStore(inner, Caches.<NexusReservation>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<NexusReservation> findNexusReservations(NexusReservationStore store, NexusReservationQuery query) {
        return query.apply(store.list());
    }
}
