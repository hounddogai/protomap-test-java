package com.acme.finance.taxops.taxlot.schedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientTaxLotAdjustmentStores {
    private LenientTaxLotAdjustmentStores() {}

    public static LenientTaxLotAdjustmentStore newMemoryLenientTaxLotAdjustmentStore() {
        return new MemoryLenientTaxLotAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientTaxLotAdjustmentStore newCachedLenientTaxLotAdjustmentStore(LenientTaxLotAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedLenientTaxLotAdjustmentStore(
                inner,
                Caches.<LenientTaxLotAdjustment>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<LenientTaxLotAdjustment> findLenientTaxLotAdjustments(LenientTaxLotAdjustmentStore store, LenientTaxLotAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
