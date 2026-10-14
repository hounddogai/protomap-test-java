package com.acme.finance.leasing.amortization.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AmortizationSnapshotStores {
    private AmortizationSnapshotStores() {}

    public static AmortizationSnapshotStore newMemoryAmortizationSnapshotStore() {
        return new MemoryAmortizationSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static AmortizationSnapshotStore newCachedAmortizationSnapshotStore(AmortizationSnapshotStore inner, int ttl, Clock clock) {
        return new CachedAmortizationSnapshotStore(
                inner,
                Caches.<AmortizationSnapshot>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<AmortizationSnapshot> findAmortizationSnapshots(AmortizationSnapshotStore store, AmortizationSnapshotQuery query) {
        return query.apply(store.list());
    }
}
