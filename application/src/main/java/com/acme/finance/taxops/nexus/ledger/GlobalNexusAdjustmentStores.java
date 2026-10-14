package com.acme.finance.taxops.nexus.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalNexusAdjustmentStores {
    private GlobalNexusAdjustmentStores() {}

    public static GlobalNexusAdjustmentStore newMemoryGlobalNexusAdjustmentStore() {
        return new MemoryGlobalNexusAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalNexusAdjustmentStore newCachedGlobalNexusAdjustmentStore(GlobalNexusAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedGlobalNexusAdjustmentStore(
                inner,
                Caches.<GlobalNexusAdjustment>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<GlobalNexusAdjustment> findGlobalNexusAdjustments(GlobalNexusAdjustmentStore store, GlobalNexusAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
