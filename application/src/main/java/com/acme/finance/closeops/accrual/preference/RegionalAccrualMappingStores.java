package com.acme.finance.closeops.accrual.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalAccrualMappingStores {
    private RegionalAccrualMappingStores() {}

    public static RegionalAccrualMappingStore newMemoryRegionalAccrualMappingStore() {
        return new MemoryRegionalAccrualMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalAccrualMappingStore newCachedRegionalAccrualMappingStore(RegionalAccrualMappingStore inner, int ttl, Clock clock) {
        return new CachedRegionalAccrualMappingStore(
                inner,
                Caches.<RegionalAccrualMapping>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RegionalAccrualMapping> findRegionalAccrualMappings(RegionalAccrualMappingStore store, RegionalAccrualMappingQuery query) {
        return query.apply(store.list());
    }
}
