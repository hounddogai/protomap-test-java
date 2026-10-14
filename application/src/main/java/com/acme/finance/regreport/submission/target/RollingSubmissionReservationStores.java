package com.acme.finance.regreport.submission.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingSubmissionReservationStores {
    private RollingSubmissionReservationStores() {}

    public static RollingSubmissionReservationStore newMemoryRollingSubmissionReservationStore() {
        return new MemoryRollingSubmissionReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingSubmissionReservationStore newCachedRollingSubmissionReservationStore(RollingSubmissionReservationStore inner, int ttl, Clock clock) {
        return new CachedRollingSubmissionReservationStore(
                inner,
                Caches.<RollingSubmissionReservation>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<RollingSubmissionReservation> findRollingSubmissionReservations(RollingSubmissionReservationStore store, RollingSubmissionReservationQuery query) {
        return query.apply(store.list());
    }
}
