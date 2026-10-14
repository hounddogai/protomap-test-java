package com.acme.finance.regreport.statutoryreturn.returngroup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredStatutoryReturnSnapshotStores {
    private TieredStatutoryReturnSnapshotStores() {}

    public static TieredStatutoryReturnSnapshotStore newMemoryTieredStatutoryReturnSnapshotStore() {
        return new MemoryTieredStatutoryReturnSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredStatutoryReturnSnapshotStore newCachedTieredStatutoryReturnSnapshotStore(TieredStatutoryReturnSnapshotStore inner, int ttl, Clock clock) {
        return new CachedTieredStatutoryReturnSnapshotStore(
                inner,
                Caches.<TieredStatutoryReturnSnapshot>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<TieredStatutoryReturnSnapshot> findTieredStatutoryReturnSnapshots(TieredStatutoryReturnSnapshotStore store, TieredStatutoryReturnSnapshotQuery query) {
        return query.apply(store.list());
    }
}
