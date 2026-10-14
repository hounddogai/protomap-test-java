package com.acme.finance.leasing.renewal.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RenewalRequestStores {
    private RenewalRequestStores() {}

    public static RenewalRequestStore newMemoryRenewalRequestStore() {
        return new MemoryRenewalRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static RenewalRequestStore newCachedRenewalRequestStore(RenewalRequestStore inner, int ttl, Clock clock) {
        return new CachedRenewalRequestStore(inner, Caches.<RenewalRequest>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<RenewalRequest> findRenewalRequests(RenewalRequestStore store, RenewalRequestQuery query) {
        return query.apply(store.list());
    }
}
