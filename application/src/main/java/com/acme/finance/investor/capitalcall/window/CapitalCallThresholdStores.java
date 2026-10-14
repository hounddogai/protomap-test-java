package com.acme.finance.investor.capitalcall.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CapitalCallThresholdStores {
    private CapitalCallThresholdStores() {}

    public static CapitalCallThresholdStore newMemoryCapitalCallThresholdStore() {
        return new MemoryCapitalCallThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static CapitalCallThresholdStore newCachedCapitalCallThresholdStore(CapitalCallThresholdStore inner, int ttl, Clock clock) {
        return new CachedCapitalCallThresholdStore(
                inner,
                Caches.<CapitalCallThreshold>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<CapitalCallThreshold> findCapitalCallThresholds(CapitalCallThresholdStore store, CapitalCallThresholdQuery query) {
        return query.apply(store.list());
    }
}
