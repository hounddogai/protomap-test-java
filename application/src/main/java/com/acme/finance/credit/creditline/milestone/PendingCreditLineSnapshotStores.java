package com.acme.finance.credit.creditline.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingCreditLineSnapshotStores {
    private PendingCreditLineSnapshotStores() {}

    public static PendingCreditLineSnapshotStore newMemoryPendingCreditLineSnapshotStore() {
        return new MemoryPendingCreditLineSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingCreditLineSnapshotStore newCachedPendingCreditLineSnapshotStore(PendingCreditLineSnapshotStore inner, int ttl, Clock clock) {
        return new CachedPendingCreditLineSnapshotStore(
                inner,
                Caches.<PendingCreditLineSnapshot>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PendingCreditLineSnapshot> findPendingCreditLineSnapshots(PendingCreditLineSnapshotStore store, PendingCreditLineSnapshotQuery query) {
        return query.apply(store.list());
    }
}
