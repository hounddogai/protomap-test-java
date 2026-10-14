package com.acme.finance.taxops.taxreturn.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingTaxReturnReservationStores {
    private RollingTaxReturnReservationStores() {}

    public static RollingTaxReturnReservationStore newMemoryRollingTaxReturnReservationStore() {
        return new MemoryRollingTaxReturnReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingTaxReturnReservationStore newCachedRollingTaxReturnReservationStore(RollingTaxReturnReservationStore inner, int ttl, Clock clock) {
        return new CachedRollingTaxReturnReservationStore(
                inner,
                Caches.<RollingTaxReturnReservation>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<RollingTaxReturnReservation> findRollingTaxReturnReservations(RollingTaxReturnReservationStore store, RollingTaxReturnReservationQuery query) {
        return query.apply(store.list());
    }
}
