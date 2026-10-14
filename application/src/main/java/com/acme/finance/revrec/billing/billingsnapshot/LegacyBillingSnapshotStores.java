package com.acme.finance.revrec.billing.billingsnapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyBillingSnapshotStores {
    private LegacyBillingSnapshotStores() {}

    public static LegacyBillingSnapshotStore newMemoryLegacyBillingSnapshotStore() {
        return new MemoryLegacyBillingSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyBillingSnapshotStore newCachedLegacyBillingSnapshotStore(LegacyBillingSnapshotStore inner, int ttl, Clock clock) {
        return new CachedLegacyBillingSnapshotStore(
                inner,
                Caches.<LegacyBillingSnapshot>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<LegacyBillingSnapshot> findLegacyBillingSnapshots(LegacyBillingSnapshotStore store, LegacyBillingSnapshotQuery query) {
        return query.apply(store.list());
    }
}
