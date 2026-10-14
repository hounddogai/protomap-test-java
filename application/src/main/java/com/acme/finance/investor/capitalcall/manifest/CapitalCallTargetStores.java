package com.acme.finance.investor.capitalcall.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CapitalCallTargetStores {
    private CapitalCallTargetStores() {}

    public static CapitalCallTargetStore newMemoryCapitalCallTargetStore() {
        return new MemoryCapitalCallTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static CapitalCallTargetStore newCachedCapitalCallTargetStore(CapitalCallTargetStore inner, int ttl, Clock clock) {
        return new CachedCapitalCallTargetStore(inner, Caches.<CapitalCallTarget>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<CapitalCallTarget> findCapitalCallTargets(CapitalCallTargetStore store, CapitalCallTargetQuery query) {
        return query.apply(store.list());
    }
}
