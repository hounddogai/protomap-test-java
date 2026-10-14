package com.acme.finance.investor.commitment.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CommitmentEntryStores {
    private CommitmentEntryStores() {}

    public static CommitmentEntryStore newMemoryCommitmentEntryStore() {
        return new MemoryCommitmentEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static CommitmentEntryStore newCachedCommitmentEntryStore(CommitmentEntryStore inner, int ttl, Clock clock) {
        return new CachedCommitmentEntryStore(inner, Caches.<CommitmentEntry>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<CommitmentEntry> findCommitmentEntries(CommitmentEntryStore store, CommitmentEntryQuery query) {
        return query.apply(store.list());
    }
}
