package com.acme.finance.regreport.validation.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ValidationSnapshotStores {
    private ValidationSnapshotStores() {}

    public static ValidationSnapshotStore newMemoryValidationSnapshotStore() {
        return new MemoryValidationSnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static ValidationSnapshotStore newCachedValidationSnapshotStore(ValidationSnapshotStore inner, int ttl, Clock clock) {
        return new CachedValidationSnapshotStore(inner, Caches.<ValidationSnapshot>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ValidationSnapshot> findValidationSnapshots(ValidationSnapshotStore store, ValidationSnapshotQuery query) {
        return query.apply(store.list());
    }
}
