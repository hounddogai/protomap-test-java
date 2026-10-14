package com.acme.finance.fpna.variance.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VarianceRequestStores {
    private VarianceRequestStores() {}

    public static VarianceRequestStore newMemoryVarianceRequestStore() {
        return new MemoryVarianceRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static VarianceRequestStore newCachedVarianceRequestStore(VarianceRequestStore inner, int ttl, Clock clock) {
        return new CachedVarianceRequestStore(inner, Caches.<VarianceRequest>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<VarianceRequest> findVarianceRequests(VarianceRequestStore store, VarianceRequestQuery query) {
        return query.apply(store.list());
    }
}
