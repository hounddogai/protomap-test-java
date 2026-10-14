package com.acme.finance.taxops.nexus.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultNexusAdjustmentStores {
    private DefaultNexusAdjustmentStores() {}

    public static DefaultNexusAdjustmentStore newMemoryDefaultNexusAdjustmentStore() {
        return new MemoryDefaultNexusAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultNexusAdjustmentStore newCachedDefaultNexusAdjustmentStore(DefaultNexusAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedDefaultNexusAdjustmentStore(
                inner,
                Caches.<DefaultNexusAdjustment>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<DefaultNexusAdjustment> findDefaultNexusAdjustments(DefaultNexusAdjustmentStore store, DefaultNexusAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
