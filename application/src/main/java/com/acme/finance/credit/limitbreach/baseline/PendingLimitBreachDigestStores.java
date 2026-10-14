package com.acme.finance.credit.limitbreach.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingLimitBreachDigestStores {
    private PendingLimitBreachDigestStores() {}

    public static PendingLimitBreachDigestStore newMemoryPendingLimitBreachDigestStore() {
        return new MemoryPendingLimitBreachDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingLimitBreachDigestStore newCachedPendingLimitBreachDigestStore(PendingLimitBreachDigestStore inner, int ttl, Clock clock) {
        return new CachedPendingLimitBreachDigestStore(
                inner,
                Caches.<PendingLimitBreachDigest>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PendingLimitBreachDigest> findPendingLimitBreachDigests(PendingLimitBreachDigestStore store, PendingLimitBreachDigestQuery query) {
        return query.apply(store.list());
    }
}
