package com.acme.finance.spendctl.policybreach.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PolicyBreachReservationStores {
    private PolicyBreachReservationStores() {}

    public static PolicyBreachReservationStore newMemoryPolicyBreachReservationStore() {
        return new MemoryPolicyBreachReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static PolicyBreachReservationStore newCachedPolicyBreachReservationStore(PolicyBreachReservationStore inner, int ttl, Clock clock) {
        return new CachedPolicyBreachReservationStore(
                inner,
                Caches.<PolicyBreachReservation>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PolicyBreachReservation> findPolicyBreachReservations(PolicyBreachReservationStore store, PolicyBreachReservationQuery query) {
        return query.apply(store.list());
    }
}
