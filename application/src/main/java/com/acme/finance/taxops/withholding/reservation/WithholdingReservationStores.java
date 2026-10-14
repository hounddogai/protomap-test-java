package com.acme.finance.taxops.withholding.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WithholdingReservationStores {
    private WithholdingReservationStores() {}

    public static WithholdingReservationStore newMemoryWithholdingReservationStore() {
        return new MemoryWithholdingReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static WithholdingReservationStore newCachedWithholdingReservationStore(WithholdingReservationStore inner, int ttl, Clock clock) {
        return new CachedWithholdingReservationStore(
                inner,
                Caches.<WithholdingReservation>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<WithholdingReservation> findWithholdingReservations(WithholdingReservationStore store, WithholdingReservationQuery query) {
        return query.apply(store.list());
    }
}
