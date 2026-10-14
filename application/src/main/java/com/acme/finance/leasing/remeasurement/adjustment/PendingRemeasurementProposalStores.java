package com.acme.finance.leasing.remeasurement.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingRemeasurementProposalStores {
    private PendingRemeasurementProposalStores() {}

    public static PendingRemeasurementProposalStore newMemoryPendingRemeasurementProposalStore() {
        return new MemoryPendingRemeasurementProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingRemeasurementProposalStore newCachedPendingRemeasurementProposalStore(PendingRemeasurementProposalStore inner, int ttl, Clock clock) {
        return new CachedPendingRemeasurementProposalStore(
                inner,
                Caches.<PendingRemeasurementProposal>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PendingRemeasurementProposal> findPendingRemeasurementProposals(PendingRemeasurementProposalStore store, PendingRemeasurementProposalQuery query) {
        return query.apply(store.list());
    }
}
