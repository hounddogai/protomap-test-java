package com.acme.finance.spendctl.spendlimit.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SpendLimitTargetStores {
    private SpendLimitTargetStores() {}

    public static SpendLimitTargetStore newMemorySpendLimitTargetStore() {
        return new MemorySpendLimitTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static SpendLimitTargetStore newCachedSpendLimitTargetStore(SpendLimitTargetStore inner, int ttl, Clock clock) {
        return new CachedSpendLimitTargetStore(inner, Caches.<SpendLimitTarget>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<SpendLimitTarget> findSpendLimitTargets(SpendLimitTargetStore store, SpendLimitTargetQuery query) {
        return query.apply(store.list());
    }
}
