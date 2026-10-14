package com.acme.finance.spendctl.spendlimit.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalSpendLimitOverrideStores {
    private GlobalSpendLimitOverrideStores() {}

    public static GlobalSpendLimitOverrideStore newMemoryGlobalSpendLimitOverrideStore() {
        return new MemoryGlobalSpendLimitOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalSpendLimitOverrideStore newCachedGlobalSpendLimitOverrideStore(GlobalSpendLimitOverrideStore inner, int ttl, Clock clock) {
        return new CachedGlobalSpendLimitOverrideStore(
                inner,
                Caches.<GlobalSpendLimitOverride>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<GlobalSpendLimitOverride> findGlobalSpendLimitOverrides(GlobalSpendLimitOverrideStore store, GlobalSpendLimitOverrideQuery query) {
        return query.apply(store.list());
    }
}
