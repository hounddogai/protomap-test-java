package com.acme.finance.revrec.deferral.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DeferralSnapshotStores {
    private DeferralSnapshotStores() {}

    public static DeferralSnapshotStore newMemoryDeferralSnapshotStore() {
        return new MemoryDeferralSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static DeferralSnapshotStore newCachedDeferralSnapshotStore(DeferralSnapshotStore inner, int ttl, Clock clock) {
        return new CachedDeferralSnapshotStore(inner, Caches.<DeferralSnapshot>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<DeferralSnapshot> findDeferralSnapshots(DeferralSnapshotStore store, DeferralSnapshotQuery query) {
        return query.apply(store.list());
    }
}
