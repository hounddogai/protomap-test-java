package com.acme.finance.investor.commitment.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CommitmentPreferenceStores {
    private CommitmentPreferenceStores() {}

    public static CommitmentPreferenceStore newMemoryCommitmentPreferenceStore() {
        return new MemoryCommitmentPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static CommitmentPreferenceStore newCachedCommitmentPreferenceStore(CommitmentPreferenceStore inner, int ttl, Clock clock) {
        return new CachedCommitmentPreferenceStore(
                inner,
                Caches.<CommitmentPreference>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<CommitmentPreference> findCommitmentPreferences(CommitmentPreferenceStore store, CommitmentPreferenceQuery query) {
        return query.apply(store.list());
    }
}
