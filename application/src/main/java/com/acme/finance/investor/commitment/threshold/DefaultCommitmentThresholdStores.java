package com.acme.finance.investor.commitment.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultCommitmentThresholdStores {
    private DefaultCommitmentThresholdStores() {}

    public static DefaultCommitmentThresholdStore newMemoryDefaultCommitmentThresholdStore() {
        return new MemoryDefaultCommitmentThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultCommitmentThresholdStore newCachedDefaultCommitmentThresholdStore(DefaultCommitmentThresholdStore inner, int ttl, Clock clock) {
        return new CachedDefaultCommitmentThresholdStore(
                inner,
                Caches.<DefaultCommitmentThreshold>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<DefaultCommitmentThreshold> findDefaultCommitmentThresholds(DefaultCommitmentThresholdStore store, DefaultCommitmentThresholdQuery query) {
        return query.apply(store.list());
    }
}
