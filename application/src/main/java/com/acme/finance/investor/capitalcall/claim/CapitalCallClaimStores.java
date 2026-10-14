package com.acme.finance.investor.capitalcall.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CapitalCallClaimStores {
    private CapitalCallClaimStores() {}

    public static CapitalCallClaimStore newMemoryCapitalCallClaimStore() {
        return new MemoryCapitalCallClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static CapitalCallClaimStore newCachedCapitalCallClaimStore(CapitalCallClaimStore inner, int ttl, Clock clock) {
        return new CachedCapitalCallClaimStore(inner, Caches.<CapitalCallClaim>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<CapitalCallClaim> findCapitalCallClaims(CapitalCallClaimStore store, CapitalCallClaimQuery query) {
        return query.apply(store.list());
    }
}
