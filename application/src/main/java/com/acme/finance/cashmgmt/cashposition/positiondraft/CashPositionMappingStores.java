package com.acme.finance.cashmgmt.cashposition.positiondraft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CashPositionMappingStores {
    private CashPositionMappingStores() {}

    public static CashPositionMappingStore newMemoryCashPositionMappingStore() {
        return new MemoryCashPositionMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static CashPositionMappingStore newCachedCashPositionMappingStore(CashPositionMappingStore inner, int ttl, Clock clock) {
        return new CachedCashPositionMappingStore(
                inner,
                Caches.<CashPositionMapping>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<CashPositionMapping> findCashPositionMappings(CashPositionMappingStore store, CashPositionMappingQuery query) {
        return query.apply(store.list());
    }
}
