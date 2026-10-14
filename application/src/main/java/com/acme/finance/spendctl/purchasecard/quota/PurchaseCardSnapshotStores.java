package com.acme.finance.spendctl.purchasecard.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PurchaseCardSnapshotStores {
    private PurchaseCardSnapshotStores() {}

    public static PurchaseCardSnapshotStore newMemoryPurchaseCardSnapshotStore() {
        return new MemoryPurchaseCardSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static PurchaseCardSnapshotStore newCachedPurchaseCardSnapshotStore(PurchaseCardSnapshotStore inner, int ttl, Clock clock) {
        return new CachedPurchaseCardSnapshotStore(
                inner,
                Caches.<PurchaseCardSnapshot>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PurchaseCardSnapshot> findPurchaseCardSnapshots(PurchaseCardSnapshotStore store, PurchaseCardSnapshotQuery query) {
        return query.apply(store.list());
    }
}
