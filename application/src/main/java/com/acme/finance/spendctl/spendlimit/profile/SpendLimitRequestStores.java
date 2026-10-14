package com.acme.finance.spendctl.spendlimit.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SpendLimitRequestStores {
    private SpendLimitRequestStores() {}

    public static SpendLimitRequestStore newMemorySpendLimitRequestStore() {
        return new MemorySpendLimitRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static SpendLimitRequestStore newCachedSpendLimitRequestStore(SpendLimitRequestStore inner, int ttl, Clock clock) {
        return new CachedSpendLimitRequestStore(inner, Caches.<SpendLimitRequest>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<SpendLimitRequest> findSpendLimitRequests(SpendLimitRequestStore store, SpendLimitRequestQuery query) {
        return query.apply(store.list());
    }
}
