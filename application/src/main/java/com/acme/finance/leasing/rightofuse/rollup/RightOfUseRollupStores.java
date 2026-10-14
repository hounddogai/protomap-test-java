package com.acme.finance.leasing.rightofuse.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RightOfUseRollupStores {
    private RightOfUseRollupStores() {}

    public static RightOfUseRollupStore newMemoryRightOfUseRollupStore() {
        return new MemoryRightOfUseRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static RightOfUseRollupStore newCachedRightOfUseRollupStore(RightOfUseRollupStore inner, int ttl, Clock clock) {
        return new CachedRightOfUseRollupStore(inner, Caches.<RightOfUseRollup>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<RightOfUseRollup> findRightOfUseRollups(RightOfUseRollupStore store, RightOfUseRollupQuery query) {
        return query.apply(store.list());
    }
}
