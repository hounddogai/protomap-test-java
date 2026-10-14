package com.acme.finance.leasing.amortization.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedAmortizationReservationStores {
    private CappedAmortizationReservationStores() {}

    public static CappedAmortizationReservationStore newMemoryCappedAmortizationReservationStore() {
        return new MemoryCappedAmortizationReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedAmortizationReservationStore newCachedCappedAmortizationReservationStore(CappedAmortizationReservationStore inner, int ttl, Clock clock) {
        return new CachedCappedAmortizationReservationStore(
                inner,
                Caches.<CappedAmortizationReservation>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<CappedAmortizationReservation> findCappedAmortizationReservations(CappedAmortizationReservationStore store, CappedAmortizationReservationQuery query) {
        return query.apply(store.list());
    }
}
