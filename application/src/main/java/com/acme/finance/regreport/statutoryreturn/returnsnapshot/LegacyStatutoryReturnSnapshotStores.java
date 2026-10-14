package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyStatutoryReturnSnapshotStores {
    private LegacyStatutoryReturnSnapshotStores() {}

    public static LegacyStatutoryReturnSnapshotStore newMemoryLegacyStatutoryReturnSnapshotStore() {
        return new MemoryLegacyStatutoryReturnSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyStatutoryReturnSnapshotStore newCachedLegacyStatutoryReturnSnapshotStore(LegacyStatutoryReturnSnapshotStore inner, int ttl, Clock clock) {
        return new CachedLegacyStatutoryReturnSnapshotStore(
                inner,
                Caches.<LegacyStatutoryReturnSnapshot>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<LegacyStatutoryReturnSnapshot> findLegacyStatutoryReturnSnapshots(LegacyStatutoryReturnSnapshotStore store, LegacyStatutoryReturnSnapshotQuery query) {
        return query.apply(store.list());
    }
}
