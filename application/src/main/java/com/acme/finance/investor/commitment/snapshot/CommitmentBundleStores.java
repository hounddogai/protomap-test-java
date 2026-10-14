package com.acme.finance.investor.commitment.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CommitmentBundleStores {
    private CommitmentBundleStores() {}

    public static CommitmentBundleStore newMemoryCommitmentBundleStore() {
        return new MemoryCommitmentBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static CommitmentBundleStore newCachedCommitmentBundleStore(CommitmentBundleStore inner, int ttl, Clock clock) {
        return new CachedCommitmentBundleStore(inner, Caches.<CommitmentBundle>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<CommitmentBundle> findCommitmentBundles(CommitmentBundleStore store, CommitmentBundleQuery query) {
        return query.apply(store.list());
    }
}
