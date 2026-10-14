package com.acme.finance.closeops.periodclose.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PeriodCloseExceptionStores {
    private PeriodCloseExceptionStores() {}

    public static PeriodCloseExceptionStore newMemoryPeriodCloseExceptionStore() {
        return new MemoryPeriodCloseExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static PeriodCloseExceptionStore newCachedPeriodCloseExceptionStore(PeriodCloseExceptionStore inner, int ttl, Clock clock) {
        return new CachedPeriodCloseExceptionStore(
                inner,
                Caches.<PeriodCloseException>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PeriodCloseException> findPeriodCloseExceptions(PeriodCloseExceptionStore store, PeriodCloseExceptionQuery query) {
        return query.apply(store.list());
    }
}
