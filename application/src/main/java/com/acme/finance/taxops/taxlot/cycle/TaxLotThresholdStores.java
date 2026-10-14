package com.acme.finance.taxops.taxlot.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxLotThresholdStores {
    private TaxLotThresholdStores() {}

    public static TaxLotThresholdStore newMemoryTaxLotThresholdStore() {
        return new MemoryTaxLotThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxLotThresholdStore newCachedTaxLotThresholdStore(TaxLotThresholdStore inner, int ttl, Clock clock) {
        return new CachedTaxLotThresholdStore(inner, Caches.<TaxLotThreshold>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<TaxLotThreshold> findTaxLotThresholds(TaxLotThresholdStore store, TaxLotThresholdQuery query) {
        return query.apply(store.list());
    }
}
