package com.acme.finance.investor.commitment.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingCommitmentSnapshotStores {
    private PendingCommitmentSnapshotStores() {}

    public static PendingCommitmentSnapshotStore newMemoryPendingCommitmentSnapshotStore() {
        return new MemoryPendingCommitmentSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingCommitmentSnapshotStore newCachedPendingCommitmentSnapshotStore(PendingCommitmentSnapshotStore inner, int ttl, Clock clock) {
        return new CachedPendingCommitmentSnapshotStore(
                inner,
                Caches.<PendingCommitmentSnapshot>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PendingCommitmentSnapshot> findPendingCommitmentSnapshots(PendingCommitmentSnapshotStore store, PendingCommitmentSnapshotQuery query) {
        return query.apply(store.list());
    }
}
