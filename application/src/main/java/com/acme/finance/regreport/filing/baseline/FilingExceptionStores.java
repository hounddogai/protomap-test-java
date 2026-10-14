package com.acme.finance.regreport.filing.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingExceptionStores {
    private FilingExceptionStores() {}

    public static FilingExceptionStore newMemoryFilingExceptionStore() {
        return new MemoryFilingExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingExceptionStore newCachedFilingExceptionStore(FilingExceptionStore inner, int ttl, Clock clock) {
        return new CachedFilingExceptionStore(inner, Caches.<FilingException>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<FilingException> findFilingExceptions(FilingExceptionStore store, FilingExceptionQuery query) {
        return query.apply(store.list());
    }
}
