package com.acme.finance.regreport.validation.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackValidationSnapshotStores {
    private FallbackValidationSnapshotStores() {}

    public static FallbackValidationSnapshotStore newMemoryFallbackValidationSnapshotStore() {
        return new MemoryFallbackValidationSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackValidationSnapshotStore newCachedFallbackValidationSnapshotStore(FallbackValidationSnapshotStore inner, int ttl, Clock clock) {
        return new CachedFallbackValidationSnapshotStore(
                inner,
                Caches.<FallbackValidationSnapshot>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<FallbackValidationSnapshot> findFallbackValidationSnapshots(FallbackValidationSnapshotStore store, FallbackValidationSnapshotQuery query) {
        return query.apply(store.list());
    }
}
