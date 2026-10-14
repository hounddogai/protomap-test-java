package com.acme.finance.investor.commitment.commitmentsnapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledCommitmentSnapshotStores {
    private ScheduledCommitmentSnapshotStores() {}

    public static ScheduledCommitmentSnapshotStore newMemoryScheduledCommitmentSnapshotStore() {
        return new MemoryScheduledCommitmentSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledCommitmentSnapshotStore newCachedScheduledCommitmentSnapshotStore(ScheduledCommitmentSnapshotStore inner, int ttl, Clock clock) {
        return new CachedScheduledCommitmentSnapshotStore(
                inner,
                Caches.<ScheduledCommitmentSnapshot>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledCommitmentSnapshot> findScheduledCommitmentSnapshots(ScheduledCommitmentSnapshotStore store, ScheduledCommitmentSnapshotQuery query) {
        return query.apply(store.list());
    }
}
