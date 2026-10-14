package com.acme.finance.investor.capitalcall.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictCapitalCallMappingStores {
    private StrictCapitalCallMappingStores() {}

    public static StrictCapitalCallMappingStore newMemoryStrictCapitalCallMappingStore() {
        return new MemoryStrictCapitalCallMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictCapitalCallMappingStore newCachedStrictCapitalCallMappingStore(StrictCapitalCallMappingStore inner, int ttl, Clock clock) {
        return new CachedStrictCapitalCallMappingStore(
                inner,
                Caches.<StrictCapitalCallMapping>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<StrictCapitalCallMapping> findStrictCapitalCallMappings(StrictCapitalCallMappingStore store, StrictCapitalCallMappingQuery query) {
        return query.apply(store.list());
    }
}
