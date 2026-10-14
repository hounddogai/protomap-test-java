package com.acme.finance.taxops.withholding.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictWithholdingAdjustmentStores {
    private StrictWithholdingAdjustmentStores() {}

    public static StrictWithholdingAdjustmentStore newMemoryStrictWithholdingAdjustmentStore() {
        return new MemoryStrictWithholdingAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictWithholdingAdjustmentStore newCachedStrictWithholdingAdjustmentStore(StrictWithholdingAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedStrictWithholdingAdjustmentStore(
                inner,
                Caches.<StrictWithholdingAdjustment>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<StrictWithholdingAdjustment> findStrictWithholdingAdjustments(StrictWithholdingAdjustmentStore store, StrictWithholdingAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
