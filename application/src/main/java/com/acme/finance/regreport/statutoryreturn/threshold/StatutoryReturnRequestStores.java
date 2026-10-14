package com.acme.finance.regreport.statutoryreturn.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StatutoryReturnRequestStores {
    private StatutoryReturnRequestStores() {}

    public static StatutoryReturnRequestStore newMemoryStatutoryReturnRequestStore() {
        return new MemoryStatutoryReturnRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static StatutoryReturnRequestStore newCachedStatutoryReturnRequestStore(StatutoryReturnRequestStore inner, int ttl, Clock clock) {
        return new CachedStatutoryReturnRequestStore(
                inner,
                Caches.<StatutoryReturnRequest>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<StatutoryReturnRequest> findStatutoryReturnRequests(StatutoryReturnRequestStore store, StatutoryReturnRequestQuery query) {
        return query.apply(store.list());
    }
}
