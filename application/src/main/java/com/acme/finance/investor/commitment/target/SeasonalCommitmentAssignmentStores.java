package com.acme.finance.investor.commitment.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalCommitmentAssignmentStores {
    private SeasonalCommitmentAssignmentStores() {}

    public static SeasonalCommitmentAssignmentStore newMemorySeasonalCommitmentAssignmentStore() {
        return new MemorySeasonalCommitmentAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalCommitmentAssignmentStore newCachedSeasonalCommitmentAssignmentStore(SeasonalCommitmentAssignmentStore inner, int ttl, Clock clock) {
        return new CachedSeasonalCommitmentAssignmentStore(
                inner,
                Caches.<SeasonalCommitmentAssignment>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalCommitmentAssignment> findSeasonalCommitmentAssignments(SeasonalCommitmentAssignmentStore store, SeasonalCommitmentAssignmentQuery query) {
        return query.apply(store.list());
    }
}
