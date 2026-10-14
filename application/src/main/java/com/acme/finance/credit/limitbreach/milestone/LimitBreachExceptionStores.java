package com.acme.finance.credit.limitbreach.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LimitBreachExceptionStores {
    private LimitBreachExceptionStores() {}

    public static LimitBreachExceptionStore newMemoryLimitBreachExceptionStore() {
        return new MemoryLimitBreachExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static LimitBreachExceptionStore newCachedLimitBreachExceptionStore(LimitBreachExceptionStore inner, int ttl, Clock clock) {
        return new CachedLimitBreachExceptionStore(
                inner,
                Caches.<LimitBreachException>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<LimitBreachException> findLimitBreachExceptions(LimitBreachExceptionStore store, LimitBreachExceptionQuery query) {
        return query.apply(store.list());
    }
}
