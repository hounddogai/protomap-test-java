package com.acme.finance.spendctl.spendlimit.limitpreference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SpendLimitThresholdStores {
    private SpendLimitThresholdStores() {}

    public static SpendLimitThresholdStore newMemorySpendLimitThresholdStore() {
        return new MemorySpendLimitThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static SpendLimitThresholdStore newCachedSpendLimitThresholdStore(SpendLimitThresholdStore inner, int ttl, Clock clock) {
        return new CachedSpendLimitThresholdStore(
                inner,
                Caches.<SpendLimitThreshold>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<SpendLimitThreshold> findSpendLimitThresholds(SpendLimitThresholdStore store, SpendLimitThresholdQuery query) {
        return query.apply(store.list());
    }
}
