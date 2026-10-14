package com.acme.finance.regreport.filing.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryFilingExceptionStores {
    private PrimaryFilingExceptionStores() {}

    public static PrimaryFilingExceptionStore newMemoryPrimaryFilingExceptionStore() {
        return new MemoryPrimaryFilingExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryFilingExceptionStore newCachedPrimaryFilingExceptionStore(PrimaryFilingExceptionStore inner, int ttl, Clock clock) {
        return new CachedPrimaryFilingExceptionStore(
                inner,
                Caches.<PrimaryFilingException>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryFilingException> findPrimaryFilingExceptions(PrimaryFilingExceptionStore store, PrimaryFilingExceptionQuery query) {
        return query.apply(store.list());
    }
}
