package com.acme.finance.spendctl.spendlimit.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultSpendLimitRequestStores {
    private DefaultSpendLimitRequestStores() {}

    public static DefaultSpendLimitRequestStore newMemoryDefaultSpendLimitRequestStore() {
        return new MemoryDefaultSpendLimitRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultSpendLimitRequestStore newCachedDefaultSpendLimitRequestStore(DefaultSpendLimitRequestStore inner, int ttl, Clock clock) {
        return new CachedDefaultSpendLimitRequestStore(
                inner,
                Caches.<DefaultSpendLimitRequest>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<DefaultSpendLimitRequest> findDefaultSpendLimitRequests(DefaultSpendLimitRequestStore store, DefaultSpendLimitRequestQuery query) {
        return query.apply(store.list());
    }
}
