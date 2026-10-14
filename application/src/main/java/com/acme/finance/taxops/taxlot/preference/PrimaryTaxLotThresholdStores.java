package com.acme.finance.taxops.taxlot.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryTaxLotThresholdStores {
    private PrimaryTaxLotThresholdStores() {}

    public static PrimaryTaxLotThresholdStore newMemoryPrimaryTaxLotThresholdStore() {
        return new MemoryPrimaryTaxLotThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryTaxLotThresholdStore newCachedPrimaryTaxLotThresholdStore(PrimaryTaxLotThresholdStore inner, int ttl, Clock clock) {
        return new CachedPrimaryTaxLotThresholdStore(
                inner,
                Caches.<PrimaryTaxLotThreshold>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryTaxLotThreshold> findPrimaryTaxLotThresholds(PrimaryTaxLotThresholdStore store, PrimaryTaxLotThresholdQuery query) {
        return query.apply(store.list());
    }
}
