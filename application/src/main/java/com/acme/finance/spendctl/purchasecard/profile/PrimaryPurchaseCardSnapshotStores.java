package com.acme.finance.spendctl.purchasecard.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryPurchaseCardSnapshotStores {
    private PrimaryPurchaseCardSnapshotStores() {}

    public static PrimaryPurchaseCardSnapshotStore newMemoryPrimaryPurchaseCardSnapshotStore() {
        return new MemoryPrimaryPurchaseCardSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryPurchaseCardSnapshotStore newCachedPrimaryPurchaseCardSnapshotStore(PrimaryPurchaseCardSnapshotStore inner, int ttl, Clock clock) {
        return new CachedPrimaryPurchaseCardSnapshotStore(
                inner,
                Caches.<PrimaryPurchaseCardSnapshot>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryPurchaseCardSnapshot> findPrimaryPurchaseCardSnapshots(PrimaryPurchaseCardSnapshotStore store, PrimaryPurchaseCardSnapshotQuery query) {
        return query.apply(store.list());
    }
}
