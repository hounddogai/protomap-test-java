package com.acme.finance.spendctl.spendlimit.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SpendLimitOverrideStores {
    private SpendLimitOverrideStores() {}

    public static SpendLimitOverrideStore newMemorySpendLimitOverrideStore() {
        return new MemorySpendLimitOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static SpendLimitOverrideStore newCachedSpendLimitOverrideStore(SpendLimitOverrideStore inner, int ttl, Clock clock) {
        return new CachedSpendLimitOverrideStore(inner, Caches.<SpendLimitOverride>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<SpendLimitOverride> findSpendLimitOverrides(SpendLimitOverrideStore store, SpendLimitOverrideQuery query) {
        return query.apply(store.list());
    }
}
