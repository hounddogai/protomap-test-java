package com.acme.finance.investor.commitment.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledCommitmentThresholdStores {
    private ScheduledCommitmentThresholdStores() {}

    public static ScheduledCommitmentThresholdStore newMemoryScheduledCommitmentThresholdStore() {
        return new MemoryScheduledCommitmentThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledCommitmentThresholdStore newCachedScheduledCommitmentThresholdStore(ScheduledCommitmentThresholdStore inner, int ttl, Clock clock) {
        return new CachedScheduledCommitmentThresholdStore(
                inner,
                Caches.<ScheduledCommitmentThreshold>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledCommitmentThreshold> findScheduledCommitmentThresholds(ScheduledCommitmentThresholdStore store, ScheduledCommitmentThresholdQuery query) {
        return query.apply(store.list());
    }
}
