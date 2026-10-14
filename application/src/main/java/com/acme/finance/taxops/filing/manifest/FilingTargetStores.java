package com.acme.finance.taxops.filing.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingTargetStores {
    private FilingTargetStores() {}

    public static FilingTargetStore newMemoryFilingTargetStore() {
        return new MemoryFilingTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingTargetStore newCachedFilingTargetStore(FilingTargetStore inner, int ttl, Clock clock) {
        return new CachedFilingTargetStore(inner, Caches.<FilingTarget>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<FilingTarget> findFilingTargets(FilingTargetStore store, FilingTargetQuery query) {
        return query.apply(store.list());
    }
}
