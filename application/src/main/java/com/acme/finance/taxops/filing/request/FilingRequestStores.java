package com.acme.finance.taxops.filing.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingRequestStores {
    private FilingRequestStores() {}

    public static FilingRequestStore newMemoryFilingRequestStore() {
        return new MemoryFilingRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingRequestStore newCachedFilingRequestStore(FilingRequestStore inner, int ttl, Clock clock) {
        return new CachedFilingRequestStore(inner, Caches.<FilingRequest>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<FilingRequest> findFilingRequests(FilingRequestStore store, FilingRequestQuery query) {
        return query.apply(store.list());
    }
}
