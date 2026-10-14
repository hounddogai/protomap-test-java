package com.acme.finance.credit.limitbreach.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LimitBreachDigestStores {
    private LimitBreachDigestStores() {}

    public static LimitBreachDigestStore newMemoryLimitBreachDigestStore() {
        return new MemoryLimitBreachDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static LimitBreachDigestStore newCachedLimitBreachDigestStore(LimitBreachDigestStore inner, int ttl, Clock clock) {
        return new CachedLimitBreachDigestStore(inner, Caches.<LimitBreachDigest>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<LimitBreachDigest> findLimitBreachDigests(LimitBreachDigestStore store, LimitBreachDigestQuery query) {
        return query.apply(store.list());
    }
}
