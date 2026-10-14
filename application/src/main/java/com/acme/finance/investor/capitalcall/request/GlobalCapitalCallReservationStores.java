package com.acme.finance.investor.capitalcall.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalCapitalCallReservationStores {
    private GlobalCapitalCallReservationStores() {}

    public static GlobalCapitalCallReservationStore newMemoryGlobalCapitalCallReservationStore() {
        return new MemoryGlobalCapitalCallReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalCapitalCallReservationStore newCachedGlobalCapitalCallReservationStore(GlobalCapitalCallReservationStore inner, int ttl, Clock clock) {
        return new CachedGlobalCapitalCallReservationStore(
                inner,
                Caches.<GlobalCapitalCallReservation>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<GlobalCapitalCallReservation> findGlobalCapitalCallReservations(GlobalCapitalCallReservationStore store, GlobalCapitalCallReservationQuery query) {
        return query.apply(store.list());
    }
}
