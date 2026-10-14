package com.acme.finance.taxops.taxreturn.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxReturnAdjustmentStores {
    private TaxReturnAdjustmentStores() {}

    public static TaxReturnAdjustmentStore newMemoryTaxReturnAdjustmentStore() {
        return new MemoryTaxReturnAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxReturnAdjustmentStore newCachedTaxReturnAdjustmentStore(TaxReturnAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedTaxReturnAdjustmentStore(inner, Caches.<TaxReturnAdjustment>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<TaxReturnAdjustment> findTaxReturnAdjustments(TaxReturnAdjustmentStore store, TaxReturnAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
