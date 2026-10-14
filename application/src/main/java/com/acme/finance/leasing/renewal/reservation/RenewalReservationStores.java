package com.acme.finance.leasing.renewal.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RenewalReservationStores {
    private RenewalReservationStores() {}

    public static RenewalReservationStore newMemoryRenewalReservationStore() {
        return new MemoryRenewalReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static RenewalReservationStore newCachedRenewalReservationStore(RenewalReservationStore inner, int ttl, Clock clock) {
        return new CachedRenewalReservationStore(inner, Caches.<RenewalReservation>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<RenewalReservation> findRenewalReservations(RenewalReservationStore store, RenewalReservationQuery query) {
        return query.apply(store.list());
    }
}
