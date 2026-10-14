package com.acme.finance.revrec.deferral.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DeferralReservationStores {
    private DeferralReservationStores() {}

    public static DeferralReservationStore newMemoryDeferralReservationStore() {
        return new MemoryDeferralReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static DeferralReservationStore newCachedDeferralReservationStore(DeferralReservationStore inner, int ttl, Clock clock) {
        return new CachedDeferralReservationStore(
                inner,
                Caches.<DeferralReservation>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<DeferralReservation> findDeferralReservations(DeferralReservationStore store, DeferralReservationQuery query) {
        return query.apply(store.list());
    }
}
