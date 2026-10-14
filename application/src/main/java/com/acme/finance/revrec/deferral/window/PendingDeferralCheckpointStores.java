package com.acme.finance.revrec.deferral.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingDeferralCheckpointStores {
    private PendingDeferralCheckpointStores() {}

    public static PendingDeferralCheckpointStore newMemoryPendingDeferralCheckpointStore() {
        return new MemoryPendingDeferralCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingDeferralCheckpointStore newCachedPendingDeferralCheckpointStore(PendingDeferralCheckpointStore inner, int ttl, Clock clock) {
        return new CachedPendingDeferralCheckpointStore(
                inner,
                Caches.<PendingDeferralCheckpoint>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PendingDeferralCheckpoint> findPendingDeferralCheckpoints(PendingDeferralCheckpointStore store, PendingDeferralCheckpointQuery query) {
        return query.apply(store.list());
    }
}
