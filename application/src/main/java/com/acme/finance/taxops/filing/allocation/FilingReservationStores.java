package com.acme.finance.taxops.filing.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingReservationStores {
    private FilingReservationStores() {}

    public static FilingReservationStore newMemoryFilingReservationStore() {
        return new MemoryFilingReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingReservationStore newCachedFilingReservationStore(FilingReservationStore inner, int ttl, Clock clock) {
        return new CachedFilingReservationStore(inner, Caches.<FilingReservation>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<FilingReservation> findFilingReservations(FilingReservationStore store, FilingReservationQuery query) {
        return query.apply(store.list());
    }
}
