package com.acme.finance.spendctl.policybreach.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredPolicyBreachReservationStores {
    private TieredPolicyBreachReservationStores() {}

    public static TieredPolicyBreachReservationStore newMemoryTieredPolicyBreachReservationStore() {
        return new MemoryTieredPolicyBreachReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredPolicyBreachReservationStore newCachedTieredPolicyBreachReservationStore(TieredPolicyBreachReservationStore inner, int ttl, Clock clock) {
        return new CachedTieredPolicyBreachReservationStore(
                inner,
                Caches.<TieredPolicyBreachReservation>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<TieredPolicyBreachReservation> findTieredPolicyBreachReservations(TieredPolicyBreachReservationStore store, TieredPolicyBreachReservationQuery query) {
        return query.apply(store.list());
    }
}
