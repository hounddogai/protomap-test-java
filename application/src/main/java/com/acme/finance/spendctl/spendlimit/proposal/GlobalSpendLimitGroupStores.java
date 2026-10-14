package com.acme.finance.spendctl.spendlimit.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalSpendLimitGroupStores {
    private GlobalSpendLimitGroupStores() {}

    public static GlobalSpendLimitGroupStore newMemoryGlobalSpendLimitGroupStore() {
        return new MemoryGlobalSpendLimitGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalSpendLimitGroupStore newCachedGlobalSpendLimitGroupStore(GlobalSpendLimitGroupStore inner, int ttl, Clock clock) {
        return new CachedGlobalSpendLimitGroupStore(
                inner,
                Caches.<GlobalSpendLimitGroup>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<GlobalSpendLimitGroup> findGlobalSpendLimitGroups(GlobalSpendLimitGroupStore store, GlobalSpendLimitGroupQuery query) {
        return query.apply(store.list());
    }
}
