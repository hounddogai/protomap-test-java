package com.acme.finance.closeops.accrual.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AccrualBaselineStores {
    private AccrualBaselineStores() {}

    public static AccrualBaselineStore newMemoryAccrualBaselineStore() {
        return new MemoryAccrualBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static AccrualBaselineStore newCachedAccrualBaselineStore(AccrualBaselineStore inner, int ttl, Clock clock) {
        return new CachedAccrualBaselineStore(inner, Caches.<AccrualBaseline>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<AccrualBaseline> findAccrualBaselines(AccrualBaselineStore store, AccrualBaselineQuery query) {
        return query.apply(store.list());
    }
}
