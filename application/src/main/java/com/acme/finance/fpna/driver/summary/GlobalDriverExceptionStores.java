package com.acme.finance.fpna.driver.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalDriverExceptionStores {
    private GlobalDriverExceptionStores() {}

    public static GlobalDriverExceptionStore newMemoryGlobalDriverExceptionStore() {
        return new MemoryGlobalDriverExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalDriverExceptionStore newCachedGlobalDriverExceptionStore(GlobalDriverExceptionStore inner, int ttl, Clock clock) {
        return new CachedGlobalDriverExceptionStore(
                inner,
                Caches.<GlobalDriverException>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<GlobalDriverException> findGlobalDriverExceptions(GlobalDriverExceptionStore store, GlobalDriverExceptionQuery query) {
        return query.apply(store.list());
    }
}
