package com.acme.finance.fpna.driver.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictDriverExceptionStores {
    private StrictDriverExceptionStores() {}

    public static StrictDriverExceptionStore newMemoryStrictDriverExceptionStore() {
        return new MemoryStrictDriverExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictDriverExceptionStore newCachedStrictDriverExceptionStore(StrictDriverExceptionStore inner, int ttl, Clock clock) {
        return new CachedStrictDriverExceptionStore(
                inner,
                Caches.<StrictDriverException>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<StrictDriverException> findStrictDriverExceptions(StrictDriverExceptionStore store, StrictDriverExceptionQuery query) {
        return query.apply(store.list());
    }
}
