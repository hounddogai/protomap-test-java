package com.acme.finance.closeops.journal.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class JournalReservationStores {
    private JournalReservationStores() {}

    public static JournalReservationStore newMemoryJournalReservationStore() {
        return new MemoryJournalReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static JournalReservationStore newCachedJournalReservationStore(JournalReservationStore inner, int ttl, Clock clock) {
        return new CachedJournalReservationStore(inner, Caches.<JournalReservation>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<JournalReservation> findJournalReservations(JournalReservationStore store, JournalReservationQuery query) {
        return query.apply(store.list());
    }
}
