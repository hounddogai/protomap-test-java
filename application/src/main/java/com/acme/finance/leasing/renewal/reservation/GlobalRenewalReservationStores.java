package com.acme.finance.leasing.renewal.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalRenewalReservationStores {
    private GlobalRenewalReservationStores() {}

    public static GlobalRenewalReservationStore newMemoryGlobalRenewalReservationStore() {
        return new MemoryGlobalRenewalReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalRenewalReservationStore newCachedGlobalRenewalReservationStore(GlobalRenewalReservationStore inner, int ttl, Clock clock) {
        return new CachedGlobalRenewalReservationStore(
                inner,
                Caches.<GlobalRenewalReservation>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<GlobalRenewalReservation> findGlobalRenewalReservations(GlobalRenewalReservationStore store, GlobalRenewalReservationQuery query) {
        return query.apply(store.list());
    }
}
