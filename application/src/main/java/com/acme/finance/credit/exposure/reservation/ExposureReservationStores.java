package com.acme.finance.credit.exposure.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ExposureReservationStores {
    private ExposureReservationStores() {}

    public static ExposureReservationStore newMemoryExposureReservationStore() {
        return new MemoryExposureReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static ExposureReservationStore newCachedExposureReservationStore(ExposureReservationStore inner, int ttl, Clock clock) {
        return new CachedExposureReservationStore(
                inner,
                Caches.<ExposureReservation>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ExposureReservation> findExposureReservations(ExposureReservationStore store, ExposureReservationQuery query) {
        return query.apply(store.list());
    }
}
