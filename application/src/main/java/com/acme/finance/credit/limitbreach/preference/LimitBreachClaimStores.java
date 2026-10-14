package com.acme.finance.credit.limitbreach.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LimitBreachClaimStores {
    private LimitBreachClaimStores() {}

    public static LimitBreachClaimStore newMemoryLimitBreachClaimStore() {
        return new MemoryLimitBreachClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static LimitBreachClaimStore newCachedLimitBreachClaimStore(LimitBreachClaimStore inner, int ttl, Clock clock) {
        return new CachedLimitBreachClaimStore(inner, Caches.<LimitBreachClaim>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<LimitBreachClaim> findLimitBreachClaims(LimitBreachClaimStore store, LimitBreachClaimQuery query) {
        return query.apply(store.list());
    }
}
