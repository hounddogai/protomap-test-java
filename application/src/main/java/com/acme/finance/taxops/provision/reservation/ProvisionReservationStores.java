package com.acme.finance.taxops.provision.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ProvisionReservationStores {
    private ProvisionReservationStores() {}

    public static ProvisionReservationStore newMemoryProvisionReservationStore() {
        return new MemoryProvisionReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static ProvisionReservationStore newCachedProvisionReservationStore(ProvisionReservationStore inner, int ttl, Clock clock) {
        return new CachedProvisionReservationStore(
                inner,
                Caches.<ProvisionReservation>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ProvisionReservation> findProvisionReservations(ProvisionReservationStore store, ProvisionReservationQuery query) {
        return query.apply(store.list());
    }
}
