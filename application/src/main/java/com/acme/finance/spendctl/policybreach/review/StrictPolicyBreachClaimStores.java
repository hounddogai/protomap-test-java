package com.acme.finance.spendctl.policybreach.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictPolicyBreachClaimStores {
    private StrictPolicyBreachClaimStores() {}

    public static StrictPolicyBreachClaimStore newMemoryStrictPolicyBreachClaimStore() {
        return new MemoryStrictPolicyBreachClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictPolicyBreachClaimStore newCachedStrictPolicyBreachClaimStore(StrictPolicyBreachClaimStore inner, int ttl, Clock clock) {
        return new CachedStrictPolicyBreachClaimStore(
                inner,
                Caches.<StrictPolicyBreachClaim>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<StrictPolicyBreachClaim> findStrictPolicyBreachClaims(StrictPolicyBreachClaimStore store, StrictPolicyBreachClaimQuery query) {
        return query.apply(store.list());
    }
}
