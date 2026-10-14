package com.acme.finance.leasing.rightofuse.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RightOfUseTierStores {
    private RightOfUseTierStores() {}

    public static RightOfUseTierStore newMemoryRightOfUseTierStore() {
        return new MemoryRightOfUseTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static RightOfUseTierStore newCachedRightOfUseTierStore(RightOfUseTierStore inner, int ttl, Clock clock) {
        return new CachedRightOfUseTierStore(inner, Caches.<RightOfUseTier>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<RightOfUseTier> findRightOfUseTiers(RightOfUseTierStore store, RightOfUseTierQuery query) {
        return query.apply(store.list());
    }
}
