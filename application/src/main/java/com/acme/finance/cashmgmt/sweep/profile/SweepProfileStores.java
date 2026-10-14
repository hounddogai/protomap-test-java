package com.acme.finance.cashmgmt.sweep.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SweepProfileStores {
    private SweepProfileStores() {}

    public static SweepProfileStore newMemorySweepProfileStore() {
        return new MemorySweepProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static SweepProfileStore newCachedSweepProfileStore(SweepProfileStore inner, int ttl, Clock clock) {
        return new CachedSweepProfileStore(inner, Caches.<SweepProfile>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<SweepProfile> findSweepProfiles(SweepProfileStore store, SweepProfileQuery query) {
        return query.apply(store.list());
    }
}
