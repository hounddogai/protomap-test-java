package com.acme.finance.leasing.rightofuse.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RightOfUseBaselineStores {
    private RightOfUseBaselineStores() {}

    public static RightOfUseBaselineStore newMemoryRightOfUseBaselineStore() {
        return new MemoryRightOfUseBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static RightOfUseBaselineStore newCachedRightOfUseBaselineStore(RightOfUseBaselineStore inner, int ttl, Clock clock) {
        return new CachedRightOfUseBaselineStore(inner, Caches.<RightOfUseBaseline>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<RightOfUseBaseline> findRightOfUseBaselines(RightOfUseBaselineStore store, RightOfUseBaselineQuery query) {
        return query.apply(store.list());
    }
}
