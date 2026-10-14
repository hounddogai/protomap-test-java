package com.acme.finance.fpna.driver.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientDriverClaimStores {
    private LenientDriverClaimStores() {}

    public static LenientDriverClaimStore newMemoryLenientDriverClaimStore() {
        return new MemoryLenientDriverClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientDriverClaimStore newCachedLenientDriverClaimStore(LenientDriverClaimStore inner, int ttl, Clock clock) {
        return new CachedLenientDriverClaimStore(inner, Caches.<LenientDriverClaim>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<LenientDriverClaim> findLenientDriverClaims(LenientDriverClaimStore store, LenientDriverClaimQuery query) {
        return query.apply(store.list());
    }
}
