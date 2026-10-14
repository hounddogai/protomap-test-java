package com.acme.finance.taxops.provision.provisionpreference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalProvisionAdjustmentStores {
    private SeasonalProvisionAdjustmentStores() {}

    public static SeasonalProvisionAdjustmentStore newMemorySeasonalProvisionAdjustmentStore() {
        return new MemorySeasonalProvisionAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalProvisionAdjustmentStore newCachedSeasonalProvisionAdjustmentStore(SeasonalProvisionAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedSeasonalProvisionAdjustmentStore(
                inner,
                Caches.<SeasonalProvisionAdjustment>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalProvisionAdjustment> findSeasonalProvisionAdjustments(SeasonalProvisionAdjustmentStore store, SeasonalProvisionAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
