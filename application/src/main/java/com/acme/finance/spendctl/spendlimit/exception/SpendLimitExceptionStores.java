package com.acme.finance.spendctl.spendlimit.exception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SpendLimitExceptionStores {
    private SpendLimitExceptionStores() {}

    public static SpendLimitExceptionStore newMemorySpendLimitExceptionStore() {
        return new MemorySpendLimitExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static SpendLimitExceptionStore newCachedSpendLimitExceptionStore(SpendLimitExceptionStore inner, int ttl, Clock clock) {
        return new CachedSpendLimitExceptionStore(inner, Caches.<SpendLimitException>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<SpendLimitException> findSpendLimitExceptions(SpendLimitExceptionStore store, SpendLimitExceptionQuery query) {
        return query.apply(store.list());
    }
}
