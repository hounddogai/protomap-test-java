package com.acme.finance.investor.capitalcall.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CapitalCallReservationStores {
    private CapitalCallReservationStores() {}

    public static CapitalCallReservationStore newMemoryCapitalCallReservationStore() {
        return new MemoryCapitalCallReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static CapitalCallReservationStore newCachedCapitalCallReservationStore(CapitalCallReservationStore inner, int ttl, Clock clock) {
        return new CachedCapitalCallReservationStore(
                inner,
                Caches.<CapitalCallReservation>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<CapitalCallReservation> findCapitalCallReservations(CapitalCallReservationStore store, CapitalCallReservationQuery query) {
        return query.apply(store.list());
    }
}
