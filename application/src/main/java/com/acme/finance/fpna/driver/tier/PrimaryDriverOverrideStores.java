package com.acme.finance.fpna.driver.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryDriverOverrideStores {
    private PrimaryDriverOverrideStores() {}

    public static PrimaryDriverOverrideStore newMemoryPrimaryDriverOverrideStore() {
        return new MemoryPrimaryDriverOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryDriverOverrideStore newCachedPrimaryDriverOverrideStore(PrimaryDriverOverrideStore inner, int ttl, Clock clock) {
        return new CachedPrimaryDriverOverrideStore(
                inner,
                Caches.<PrimaryDriverOverride>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryDriverOverride> findPrimaryDriverOverrides(PrimaryDriverOverrideStore store, PrimaryDriverOverrideQuery query) {
        return query.apply(store.list());
    }
}
