package com.acme.finance.taxops.provision.provisionprofile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ProvisionAdjustmentStores {
    private ProvisionAdjustmentStores() {}

    public static ProvisionAdjustmentStore newMemoryProvisionAdjustmentStore() {
        return new MemoryProvisionAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static ProvisionAdjustmentStore newCachedProvisionAdjustmentStore(ProvisionAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedProvisionAdjustmentStore(
                inner,
                Caches.<ProvisionAdjustment>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ProvisionAdjustment> findProvisionAdjustments(ProvisionAdjustmentStore store, ProvisionAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
