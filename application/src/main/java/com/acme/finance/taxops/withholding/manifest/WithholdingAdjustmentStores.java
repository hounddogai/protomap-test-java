package com.acme.finance.taxops.withholding.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WithholdingAdjustmentStores {
    private WithholdingAdjustmentStores() {}

    public static WithholdingAdjustmentStore newMemoryWithholdingAdjustmentStore() {
        return new MemoryWithholdingAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static WithholdingAdjustmentStore newCachedWithholdingAdjustmentStore(WithholdingAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedWithholdingAdjustmentStore(
                inner,
                Caches.<WithholdingAdjustment>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<WithholdingAdjustment> findWithholdingAdjustments(WithholdingAdjustmentStore store, WithholdingAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
