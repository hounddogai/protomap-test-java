package com.acme.finance.regreport.attestation.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AttestationMilestoneStores {
    private AttestationMilestoneStores() {}

    public static AttestationMilestoneStore newMemoryAttestationMilestoneStore() {
        return new MemoryAttestationMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static AttestationMilestoneStore newCachedAttestationMilestoneStore(AttestationMilestoneStore inner, int ttl, Clock clock) {
        return new CachedAttestationMilestoneStore(
                inner,
                Caches.<AttestationMilestone>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<AttestationMilestone> findAttestationMilestones(AttestationMilestoneStore store, AttestationMilestoneQuery query) {
        return query.apply(store.list());
    }
}
