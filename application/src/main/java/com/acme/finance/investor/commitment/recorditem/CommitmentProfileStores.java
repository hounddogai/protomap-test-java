package com.acme.finance.investor.commitment.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CommitmentProfileStores {
    private CommitmentProfileStores() {}

    public static CommitmentProfileStore newMemoryCommitmentProfileStore() {
        return new MemoryCommitmentProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static CommitmentProfileStore newCachedCommitmentProfileStore(CommitmentProfileStore inner, int ttl, Clock clock) {
        return new CachedCommitmentProfileStore(inner, Caches.<CommitmentProfile>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<CommitmentProfile> findCommitmentProfiles(CommitmentProfileStore store, CommitmentProfileQuery query) {
        return query.apply(store.list());
    }
}
