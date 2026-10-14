package com.acme.finance.regreport.statutoryreturn.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyStatutoryReturnReservationStores {
    private LegacyStatutoryReturnReservationStores() {}

    public static LegacyStatutoryReturnReservationStore newMemoryLegacyStatutoryReturnReservationStore() {
        return new MemoryLegacyStatutoryReturnReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyStatutoryReturnReservationStore newCachedLegacyStatutoryReturnReservationStore(LegacyStatutoryReturnReservationStore inner, int ttl, Clock clock) {
        return new CachedLegacyStatutoryReturnReservationStore(
                inner,
                Caches.<LegacyStatutoryReturnReservation>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<LegacyStatutoryReturnReservation> findLegacyStatutoryReturnReservations(LegacyStatutoryReturnReservationStore store, LegacyStatutoryReturnReservationQuery query) {
        return query.apply(store.list());
    }
}
