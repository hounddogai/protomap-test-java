package com.acme.finance.taxops.withholding.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveWithholdingThresholdStores {
    private AdaptiveWithholdingThresholdStores() {}

    public static AdaptiveWithholdingThresholdStore newMemoryAdaptiveWithholdingThresholdStore() {
        return new MemoryAdaptiveWithholdingThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveWithholdingThresholdStore newCachedAdaptiveWithholdingThresholdStore(AdaptiveWithholdingThresholdStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveWithholdingThresholdStore(
                inner,
                Caches.<AdaptiveWithholdingThreshold>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveWithholdingThreshold> findAdaptiveWithholdingThresholds(AdaptiveWithholdingThresholdStore store, AdaptiveWithholdingThresholdQuery query) {
        return query.apply(store.list());
    }
}
