package com.acme.finance.taxops.withholding.withholdingreview;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedWithholdingRequestStores {
    private WeightedWithholdingRequestStores() {}

    public static WeightedWithholdingRequestStore newMemoryWeightedWithholdingRequestStore() {
        return new MemoryWeightedWithholdingRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedWithholdingRequestStore newCachedWeightedWithholdingRequestStore(WeightedWithholdingRequestStore inner, int ttl, Clock clock) {
        return new CachedWeightedWithholdingRequestStore(
                inner,
                Caches.<WeightedWithholdingRequest>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<WeightedWithholdingRequest> findWeightedWithholdingRequests(WeightedWithholdingRequestStore store, WeightedWithholdingRequestQuery query) {
        return query.apply(store.list());
    }
}
