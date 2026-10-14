package com.acme.finance.spendctl.policybreach.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedPolicyBreachClaimStores {
    private CappedPolicyBreachClaimStores() {}

    public static CappedPolicyBreachClaimStore newMemoryCappedPolicyBreachClaimStore() {
        return new MemoryCappedPolicyBreachClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedPolicyBreachClaimStore newCachedCappedPolicyBreachClaimStore(CappedPolicyBreachClaimStore inner, int ttl, Clock clock) {
        return new CachedCappedPolicyBreachClaimStore(
                inner,
                Caches.<CappedPolicyBreachClaim>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<CappedPolicyBreachClaim> findCappedPolicyBreachClaims(CappedPolicyBreachClaimStore store, CappedPolicyBreachClaimQuery query) {
        return query.apply(store.list());
    }
}
