package com.acme.finance.cashmgmt.cashposition.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CashPositionReservationStores {
    private CashPositionReservationStores() {}

    public static CashPositionReservationStore newMemoryCashPositionReservationStore() {
        return new MemoryCashPositionReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static CashPositionReservationStore newCachedCashPositionReservationStore(CashPositionReservationStore inner, int ttl, Clock clock) {
        return new CachedCashPositionReservationStore(
                inner,
                Caches.<CashPositionReservation>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<CashPositionReservation> findCashPositionReservations(CashPositionReservationStore store, CashPositionReservationQuery query) {
        return query.apply(store.list());
    }
}
