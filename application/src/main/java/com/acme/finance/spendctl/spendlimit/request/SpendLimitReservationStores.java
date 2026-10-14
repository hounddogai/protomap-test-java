package com.acme.finance.spendctl.spendlimit.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SpendLimitReservationStores {
    private SpendLimitReservationStores() {}

    public static SpendLimitReservationStore newMemorySpendLimitReservationStore() {
        return new MemorySpendLimitReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static SpendLimitReservationStore newCachedSpendLimitReservationStore(SpendLimitReservationStore inner, int ttl, Clock clock) {
        return new CachedSpendLimitReservationStore(
                inner,
                Caches.<SpendLimitReservation>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<SpendLimitReservation> findSpendLimitReservations(SpendLimitReservationStore store, SpendLimitReservationQuery query) {
        return query.apply(store.list());
    }
}
