package com.acme.finance.closeops.accrual.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyAccrualAdjustmentStores {
    private LegacyAccrualAdjustmentStores() {}

    public static LegacyAccrualAdjustmentStore newMemoryLegacyAccrualAdjustmentStore() {
        return new MemoryLegacyAccrualAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyAccrualAdjustmentStore newCachedLegacyAccrualAdjustmentStore(LegacyAccrualAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedLegacyAccrualAdjustmentStore(
                inner,
                Caches.<LegacyAccrualAdjustment>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<LegacyAccrualAdjustment> findLegacyAccrualAdjustments(LegacyAccrualAdjustmentStore store, LegacyAccrualAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
