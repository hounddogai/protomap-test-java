package com.acme.finance.taxops.withholding.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalWithholdingThresholdStores {
    private GlobalWithholdingThresholdStores() {}

    public static GlobalWithholdingThresholdStore newMemoryGlobalWithholdingThresholdStore() {
        return new MemoryGlobalWithholdingThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalWithholdingThresholdStore newCachedGlobalWithholdingThresholdStore(GlobalWithholdingThresholdStore inner, int ttl, Clock clock) {
        return new CachedGlobalWithholdingThresholdStore(
                inner,
                Caches.<GlobalWithholdingThreshold>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<GlobalWithholdingThreshold> findGlobalWithholdingThresholds(GlobalWithholdingThresholdStore store, GlobalWithholdingThresholdQuery query) {
        return query.apply(store.list());
    }
}
