package com.acme.finance.revrec.billing.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultBillingSnapshotStores {
    private DefaultBillingSnapshotStores() {}

    public static DefaultBillingSnapshotStore newMemoryDefaultBillingSnapshotStore() {
        return new MemoryDefaultBillingSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultBillingSnapshotStore newCachedDefaultBillingSnapshotStore(DefaultBillingSnapshotStore inner, int ttl, Clock clock) {
        return new CachedDefaultBillingSnapshotStore(
                inner,
                Caches.<DefaultBillingSnapshot>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<DefaultBillingSnapshot> findDefaultBillingSnapshots(DefaultBillingSnapshotStore store, DefaultBillingSnapshotQuery query) {
        return query.apply(store.list());
    }
}
