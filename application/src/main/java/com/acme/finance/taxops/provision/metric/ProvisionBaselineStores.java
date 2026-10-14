package com.acme.finance.taxops.provision.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ProvisionBaselineStores {
    private ProvisionBaselineStores() {}

    public static ProvisionBaselineStore newMemoryProvisionBaselineStore() {
        return new MemoryProvisionBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static ProvisionBaselineStore newCachedProvisionBaselineStore(ProvisionBaselineStore inner, int ttl, Clock clock) {
        return new CachedProvisionBaselineStore(inner, Caches.<ProvisionBaseline>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ProvisionBaseline> findProvisionBaselines(ProvisionBaselineStore store, ProvisionBaselineQuery query) {
        return query.apply(store.list());
    }
}
