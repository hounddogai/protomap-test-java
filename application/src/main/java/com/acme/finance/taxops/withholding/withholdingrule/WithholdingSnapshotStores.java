package com.acme.finance.taxops.withholding.withholdingrule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WithholdingSnapshotStores {
    private WithholdingSnapshotStores() {}

    public static WithholdingSnapshotStore newMemoryWithholdingSnapshotStore() {
        return new MemoryWithholdingSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static WithholdingSnapshotStore newCachedWithholdingSnapshotStore(WithholdingSnapshotStore inner, int ttl, Clock clock) {
        return new CachedWithholdingSnapshotStore(
                inner,
                Caches.<WithholdingSnapshot>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<WithholdingSnapshot> findWithholdingSnapshots(WithholdingSnapshotStore store, WithholdingSnapshotQuery query) {
        return query.apply(store.list());
    }
}
