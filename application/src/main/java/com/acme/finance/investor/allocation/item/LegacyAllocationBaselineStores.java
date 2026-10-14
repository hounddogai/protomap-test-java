package com.acme.finance.investor.allocation.item;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyAllocationBaselineStores {
    private LegacyAllocationBaselineStores() {}

    public static LegacyAllocationBaselineStore newMemoryLegacyAllocationBaselineStore() {
        return new MemoryLegacyAllocationBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyAllocationBaselineStore newCachedLegacyAllocationBaselineStore(LegacyAllocationBaselineStore inner, int ttl, Clock clock) {
        return new CachedLegacyAllocationBaselineStore(
                inner,
                Caches.<LegacyAllocationBaseline>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<LegacyAllocationBaseline> findLegacyAllocationBaselines(LegacyAllocationBaselineStore store, LegacyAllocationBaselineQuery query) {
        return query.apply(store.list());
    }
}
