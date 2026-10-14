package com.acme.finance.leasing.renewal.exception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RenewalExceptionStores {
    private RenewalExceptionStores() {}

    public static RenewalExceptionStore newMemoryRenewalExceptionStore() {
        return new MemoryRenewalExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static RenewalExceptionStore newCachedRenewalExceptionStore(RenewalExceptionStore inner, int ttl, Clock clock) {
        return new CachedRenewalExceptionStore(inner, Caches.<RenewalException>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<RenewalException> findRenewalExceptions(RenewalExceptionStore store, RenewalExceptionQuery query) {
        return query.apply(store.list());
    }
}
