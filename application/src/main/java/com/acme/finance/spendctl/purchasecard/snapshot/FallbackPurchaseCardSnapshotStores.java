package com.acme.finance.spendctl.purchasecard.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackPurchaseCardSnapshotStores {
    private FallbackPurchaseCardSnapshotStores() {}

    public static FallbackPurchaseCardSnapshotStore newMemoryFallbackPurchaseCardSnapshotStore() {
        return new MemoryFallbackPurchaseCardSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackPurchaseCardSnapshotStore newCachedFallbackPurchaseCardSnapshotStore(FallbackPurchaseCardSnapshotStore inner, int ttl, Clock clock) {
        return new CachedFallbackPurchaseCardSnapshotStore(
                inner,
                Caches.<FallbackPurchaseCardSnapshot>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<FallbackPurchaseCardSnapshot> findFallbackPurchaseCardSnapshots(FallbackPurchaseCardSnapshotStore store, FallbackPurchaseCardSnapshotQuery query) {
        return query.apply(store.list());
    }
}
