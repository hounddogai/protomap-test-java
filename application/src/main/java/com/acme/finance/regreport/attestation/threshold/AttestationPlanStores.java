package com.acme.finance.regreport.attestation.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AttestationPlanStores {
    private AttestationPlanStores() {}

    public static AttestationPlanStore newMemoryAttestationPlanStore() {
        return new MemoryAttestationPlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static AttestationPlanStore newCachedAttestationPlanStore(AttestationPlanStore inner, int ttl, Clock clock) {
        return new CachedAttestationPlanStore(inner, Caches.<AttestationPlan>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<AttestationPlan> findAttestationPlans(AttestationPlanStore store, AttestationPlanQuery query) {
        return query.apply(store.list());
    }
}
