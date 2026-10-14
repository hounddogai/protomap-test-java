package com.acme.finance.leasing.remeasurement.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RemeasurementProposalStores {
    private RemeasurementProposalStores() {}

    public static RemeasurementProposalStore newMemoryRemeasurementProposalStore() {
        return new MemoryRemeasurementProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static RemeasurementProposalStore newCachedRemeasurementProposalStore(RemeasurementProposalStore inner, int ttl, Clock clock) {
        return new CachedRemeasurementProposalStore(
                inner,
                Caches.<RemeasurementProposal>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RemeasurementProposal> findRemeasurementProposals(RemeasurementProposalStore store, RemeasurementProposalQuery query) {
        return query.apply(store.list());
    }
}
