package com.acme.finance.leasing.rightofuse.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryRightOfUseOverrideStores {
    private PrimaryRightOfUseOverrideStores() {}

    public static PrimaryRightOfUseOverrideStore newMemoryPrimaryRightOfUseOverrideStore() {
        return new MemoryPrimaryRightOfUseOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryRightOfUseOverrideStore newCachedPrimaryRightOfUseOverrideStore(PrimaryRightOfUseOverrideStore inner, int ttl, Clock clock) {
        return new CachedPrimaryRightOfUseOverrideStore(
                inner,
                Caches.<PrimaryRightOfUseOverride>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryRightOfUseOverride> findPrimaryRightOfUseOverrides(PrimaryRightOfUseOverrideStore store, PrimaryRightOfUseOverrideQuery query) {
        return query.apply(store.list());
    }
}
