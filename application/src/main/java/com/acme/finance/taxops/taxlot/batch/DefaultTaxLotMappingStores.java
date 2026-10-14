package com.acme.finance.taxops.taxlot.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultTaxLotMappingStores {
    private DefaultTaxLotMappingStores() {}

    public static DefaultTaxLotMappingStore newMemoryDefaultTaxLotMappingStore() {
        return new MemoryDefaultTaxLotMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultTaxLotMappingStore newCachedDefaultTaxLotMappingStore(DefaultTaxLotMappingStore inner, int ttl, Clock clock) {
        return new CachedDefaultTaxLotMappingStore(
                inner,
                Caches.<DefaultTaxLotMapping>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<DefaultTaxLotMapping> findDefaultTaxLotMappings(DefaultTaxLotMappingStore store, DefaultTaxLotMappingQuery query) {
        return query.apply(store.list());
    }
}
