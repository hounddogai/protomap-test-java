package com.acme.finance.taxops.taxreturn.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxReturnMappingStores {
    private TaxReturnMappingStores() {}

    public static TaxReturnMappingStore newMemoryTaxReturnMappingStore() {
        return new MemoryTaxReturnMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxReturnMappingStore newCachedTaxReturnMappingStore(TaxReturnMappingStore inner, int ttl, Clock clock) {
        return new CachedTaxReturnMappingStore(inner, Caches.<TaxReturnMapping>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<TaxReturnMapping> findTaxReturnMappings(TaxReturnMappingStore store, TaxReturnMappingQuery query) {
        return query.apply(store.list());
    }
}
