package com.acme.finance.fpna.variance.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VarianceReservationStores {
    private VarianceReservationStores() {}

    public static VarianceReservationStore newMemoryVarianceReservationStore() {
        return new MemoryVarianceReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static VarianceReservationStore newCachedVarianceReservationStore(VarianceReservationStore inner, int ttl, Clock clock) {
        return new CachedVarianceReservationStore(
                inner,
                Caches.<VarianceReservation>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<VarianceReservation> findVarianceReservations(VarianceReservationStore store, VarianceReservationQuery query) {
        return query.apply(store.list());
    }
}
