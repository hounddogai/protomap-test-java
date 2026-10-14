package com.acme.finance.taxops.taxreturn.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalTaxReturnAdjustmentStores {
    private RegionalTaxReturnAdjustmentStores() {}

    public static RegionalTaxReturnAdjustmentStore newMemoryRegionalTaxReturnAdjustmentStore() {
        return new MemoryRegionalTaxReturnAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalTaxReturnAdjustmentStore newCachedRegionalTaxReturnAdjustmentStore(RegionalTaxReturnAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedRegionalTaxReturnAdjustmentStore(
                inner,
                Caches.<RegionalTaxReturnAdjustment>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<RegionalTaxReturnAdjustment> findRegionalTaxReturnAdjustments(RegionalTaxReturnAdjustmentStore store, RegionalTaxReturnAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
