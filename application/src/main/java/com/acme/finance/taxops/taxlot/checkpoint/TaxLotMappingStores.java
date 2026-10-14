package com.acme.finance.taxops.taxlot.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxLotMappingStores {
    private TaxLotMappingStores() {}

    public static TaxLotMappingStore newMemoryTaxLotMappingStore() {
        return new MemoryTaxLotMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxLotMappingStore newCachedTaxLotMappingStore(TaxLotMappingStore inner, int ttl, Clock clock) {
        return new CachedTaxLotMappingStore(inner, Caches.<TaxLotMapping>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<TaxLotMapping> findTaxLotMappings(TaxLotMappingStore store, TaxLotMappingQuery query) {
        return query.apply(store.list());
    }
}
