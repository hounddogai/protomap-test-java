package com.acme.finance.investor.nav.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NavClaimStores {
    private NavClaimStores() {}

    public static NavClaimStore newMemoryNavClaimStore() {
        return new MemoryNavClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static NavClaimStore newCachedNavClaimStore(NavClaimStore inner, int ttl, Clock clock) {
        return new CachedNavClaimStore(inner, Caches.<NavClaim>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<NavClaim> findNavClaims(NavClaimStore store, NavClaimQuery query) {
        return query.apply(store.list());
    }
}
