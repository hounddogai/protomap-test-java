package com.acme.finance.investor.commitment.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CommitmentDigestStores {
    private CommitmentDigestStores() {}

    public static CommitmentDigestStore newMemoryCommitmentDigestStore() {
        return new MemoryCommitmentDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static CommitmentDigestStore newCachedCommitmentDigestStore(CommitmentDigestStore inner, int ttl, Clock clock) {
        return new CachedCommitmentDigestStore(inner, Caches.<CommitmentDigest>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<CommitmentDigest> findCommitmentDigests(CommitmentDigestStore store, CommitmentDigestQuery query) {
        return query.apply(store.list());
    }
}
