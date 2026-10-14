package com.acme.finance.investor.capitalcall.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CapitalCallRequestStores {
    private CapitalCallRequestStores() {}

    public static CapitalCallRequestStore newMemoryCapitalCallRequestStore() {
        return new MemoryCapitalCallRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static CapitalCallRequestStore newCachedCapitalCallRequestStore(CapitalCallRequestStore inner, int ttl, Clock clock) {
        return new CachedCapitalCallRequestStore(inner, Caches.<CapitalCallRequest>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<CapitalCallRequest> findCapitalCallRequests(CapitalCallRequestStore store, CapitalCallRequestQuery query) {
        return query.apply(store.list());
    }
}
