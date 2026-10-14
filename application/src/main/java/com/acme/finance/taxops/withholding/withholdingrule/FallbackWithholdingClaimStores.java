package com.acme.finance.taxops.withholding.withholdingrule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackWithholdingClaimStores {
    private FallbackWithholdingClaimStores() {}

    public static FallbackWithholdingClaimStore newMemoryFallbackWithholdingClaimStore() {
        return new MemoryFallbackWithholdingClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackWithholdingClaimStore newCachedFallbackWithholdingClaimStore(FallbackWithholdingClaimStore inner, int ttl, Clock clock) {
        return new CachedFallbackWithholdingClaimStore(
                inner,
                Caches.<FallbackWithholdingClaim>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<FallbackWithholdingClaim> findFallbackWithholdingClaims(FallbackWithholdingClaimStore store, FallbackWithholdingClaimQuery query) {
        return query.apply(store.list());
    }
}
