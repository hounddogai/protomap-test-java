package com.acme.finance.investor.commitment.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingCommitmentWindowStores {
    private PendingCommitmentWindowStores() {}

    public static PendingCommitmentWindowStore newMemoryPendingCommitmentWindowStore() {
        return new MemoryPendingCommitmentWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingCommitmentWindowStore newCachedPendingCommitmentWindowStore(PendingCommitmentWindowStore inner, int ttl, Clock clock) {
        return new CachedPendingCommitmentWindowStore(
                inner,
                Caches.<PendingCommitmentWindow>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PendingCommitmentWindow> findPendingCommitmentWindows(PendingCommitmentWindowStore store, PendingCommitmentWindowQuery query) {
        return query.apply(store.list());
    }
}
