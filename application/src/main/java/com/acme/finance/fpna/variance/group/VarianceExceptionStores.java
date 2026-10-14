package com.acme.finance.fpna.variance.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VarianceExceptionStores {
    private VarianceExceptionStores() {}

    public static VarianceExceptionStore newMemoryVarianceExceptionStore() {
        return new MemoryVarianceExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static VarianceExceptionStore newCachedVarianceExceptionStore(VarianceExceptionStore inner, int ttl, Clock clock) {
        return new CachedVarianceExceptionStore(inner, Caches.<VarianceException>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<VarianceException> findVarianceExceptions(VarianceExceptionStore store, VarianceExceptionQuery query) {
        return query.apply(store.list());
    }
}
