package com.acme.finance.leasing.rightofuse.usetier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryRightOfUseTierStores {
    private PrimaryRightOfUseTierStores() {}

    public static PrimaryRightOfUseTierStore newMemoryPrimaryRightOfUseTierStore() {
        return new MemoryPrimaryRightOfUseTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryRightOfUseTierStore newCachedPrimaryRightOfUseTierStore(PrimaryRightOfUseTierStore inner, int ttl, Clock clock) {
        return new CachedPrimaryRightOfUseTierStore(
                inner,
                Caches.<PrimaryRightOfUseTier>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryRightOfUseTier> findPrimaryRightOfUseTiers(PrimaryRightOfUseTierStore store, PrimaryRightOfUseTierQuery query) {
        return query.apply(store.list());
    }
}
