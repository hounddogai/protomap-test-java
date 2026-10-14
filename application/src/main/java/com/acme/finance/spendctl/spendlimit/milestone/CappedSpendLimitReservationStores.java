package com.acme.finance.spendctl.spendlimit.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedSpendLimitReservationStores {
    private CappedSpendLimitReservationStores() {}

    public static CappedSpendLimitReservationStore newMemoryCappedSpendLimitReservationStore() {
        return new MemoryCappedSpendLimitReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedSpendLimitReservationStore newCachedCappedSpendLimitReservationStore(CappedSpendLimitReservationStore inner, int ttl, Clock clock) {
        return new CachedCappedSpendLimitReservationStore(
                inner,
                Caches.<CappedSpendLimitReservation>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<CappedSpendLimitReservation> findCappedSpendLimitReservations(CappedSpendLimitReservationStore store, CappedSpendLimitReservationQuery query) {
        return query.apply(store.list());
    }
}
