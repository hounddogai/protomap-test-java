package com.acme.finance.investor.commitment.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CommitmentDraftStores {
    private CommitmentDraftStores() {}

    public static CommitmentDraftStore newMemoryCommitmentDraftStore() {
        return new MemoryCommitmentDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static CommitmentDraftStore newCachedCommitmentDraftStore(CommitmentDraftStore inner, int ttl, Clock clock) {
        return new CachedCommitmentDraftStore(inner, Caches.<CommitmentDraft>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<CommitmentDraft> findCommitmentDrafts(CommitmentDraftStore store, CommitmentDraftQuery query) {
        return query.apply(store.list());
    }
}
