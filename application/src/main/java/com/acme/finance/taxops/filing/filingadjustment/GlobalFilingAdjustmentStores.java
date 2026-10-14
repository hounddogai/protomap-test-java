package com.acme.finance.taxops.filing.filingadjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalFilingAdjustmentStores {
    private GlobalFilingAdjustmentStores() {}

    public static GlobalFilingAdjustmentStore newMemoryGlobalFilingAdjustmentStore() {
        return new MemoryGlobalFilingAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalFilingAdjustmentStore newCachedGlobalFilingAdjustmentStore(GlobalFilingAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedGlobalFilingAdjustmentStore(
                inner,
                Caches.<GlobalFilingAdjustment>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<GlobalFilingAdjustment> findGlobalFilingAdjustments(GlobalFilingAdjustmentStore store, GlobalFilingAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
