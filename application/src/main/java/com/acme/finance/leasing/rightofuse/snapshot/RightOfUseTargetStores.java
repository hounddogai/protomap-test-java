package com.acme.finance.leasing.rightofuse.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RightOfUseTargetStores {
    private RightOfUseTargetStores() {}

    public static RightOfUseTargetStore newMemoryRightOfUseTargetStore() {
        return new MemoryRightOfUseTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static RightOfUseTargetStore newCachedRightOfUseTargetStore(RightOfUseTargetStore inner, int ttl, Clock clock) {
        return new CachedRightOfUseTargetStore(inner, Caches.<RightOfUseTarget>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<RightOfUseTarget> findRightOfUseTargets(RightOfUseTargetStore store, RightOfUseTargetQuery query) {
        return query.apply(store.list());
    }
}
