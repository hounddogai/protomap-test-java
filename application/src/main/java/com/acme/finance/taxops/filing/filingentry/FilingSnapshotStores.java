package com.acme.finance.taxops.filing.filingentry;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingSnapshotStores {
    private FilingSnapshotStores() {}

    public static FilingSnapshotStore newMemoryFilingSnapshotStore() {
        return new MemoryFilingSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingSnapshotStore newCachedFilingSnapshotStore(FilingSnapshotStore inner, int ttl, Clock clock) {
        return new CachedFilingSnapshotStore(inner, Caches.<FilingSnapshot>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<FilingSnapshot> findFilingSnapshots(FilingSnapshotStore store, FilingSnapshotQuery query) {
        return query.apply(store.list());
    }
}
