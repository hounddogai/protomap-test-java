package com.acme.finance.regreport.statutoryreturn.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StatutoryReturnSnapshotStores {
    private StatutoryReturnSnapshotStores() {}

    public static StatutoryReturnSnapshotStore newMemoryStatutoryReturnSnapshotStore() {
        return new MemoryStatutoryReturnSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static StatutoryReturnSnapshotStore newCachedStatutoryReturnSnapshotStore(StatutoryReturnSnapshotStore inner, int ttl, Clock clock) {
        return new CachedStatutoryReturnSnapshotStore(
                inner,
                Caches.<StatutoryReturnSnapshot>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<StatutoryReturnSnapshot> findStatutoryReturnSnapshots(StatutoryReturnSnapshotStore store, StatutoryReturnSnapshotQuery query) {
        return query.apply(store.list());
    }
}
