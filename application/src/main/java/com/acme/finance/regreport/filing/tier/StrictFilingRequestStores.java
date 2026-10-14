package com.acme.finance.regreport.filing.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictFilingRequestStores {
    private StrictFilingRequestStores() {}

    public static StrictFilingRequestStore newMemoryStrictFilingRequestStore() {
        return new MemoryStrictFilingRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictFilingRequestStore newCachedStrictFilingRequestStore(StrictFilingRequestStore inner, int ttl, Clock clock) {
        return new CachedStrictFilingRequestStore(
                inner,
                Caches.<StrictFilingRequest>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<StrictFilingRequest> findStrictFilingRequests(StrictFilingRequestStore store, StrictFilingRequestQuery query) {
        return query.apply(store.list());
    }
}
