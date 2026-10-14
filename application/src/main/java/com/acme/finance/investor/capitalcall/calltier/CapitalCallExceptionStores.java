package com.acme.finance.investor.capitalcall.calltier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CapitalCallExceptionStores {
    private CapitalCallExceptionStores() {}

    public static CapitalCallExceptionStore newMemoryCapitalCallExceptionStore() {
        return new MemoryCapitalCallExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static CapitalCallExceptionStore newCachedCapitalCallExceptionStore(CapitalCallExceptionStore inner, int ttl, Clock clock) {
        return new CachedCapitalCallExceptionStore(
                inner,
                Caches.<CapitalCallException>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<CapitalCallException> findCapitalCallExceptions(CapitalCallExceptionStore store, CapitalCallExceptionQuery query) {
        return query.apply(store.list());
    }
}
