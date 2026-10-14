package com.acme.finance.taxops.taxlot.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxLotAdjustmentStores {
    private TaxLotAdjustmentStores() {}

    public static TaxLotAdjustmentStore newMemoryTaxLotAdjustmentStore() {
        return new MemoryTaxLotAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxLotAdjustmentStore newCachedTaxLotAdjustmentStore(TaxLotAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedTaxLotAdjustmentStore(inner, Caches.<TaxLotAdjustment>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<TaxLotAdjustment> findTaxLotAdjustments(TaxLotAdjustmentStore store, TaxLotAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
