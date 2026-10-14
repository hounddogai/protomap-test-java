package com.acme.finance.regreport.submission.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SubmissionReservationStores {
    private SubmissionReservationStores() {}

    public static SubmissionReservationStore newMemorySubmissionReservationStore() {
        return new MemorySubmissionReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static SubmissionReservationStore newCachedSubmissionReservationStore(SubmissionReservationStore inner, int ttl, Clock clock) {
        return new CachedSubmissionReservationStore(
                inner,
                Caches.<SubmissionReservation>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<SubmissionReservation> findSubmissionReservations(SubmissionReservationStore store, SubmissionReservationQuery query) {
        return query.apply(store.list());
    }
}
