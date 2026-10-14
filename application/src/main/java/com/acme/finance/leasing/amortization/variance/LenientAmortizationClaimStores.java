package com.acme.finance.leasing.amortization.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientAmortizationClaimStores {
    private LenientAmortizationClaimStores() {}

    public static LenientAmortizationClaimStore newMemoryLenientAmortizationClaimStore() {
        return new MemoryLenientAmortizationClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientAmortizationClaimStore newCachedLenientAmortizationClaimStore(LenientAmortizationClaimStore inner, int ttl, Clock clock) {
        return new CachedLenientAmortizationClaimStore(
                inner,
                Caches.<LenientAmortizationClaim>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<LenientAmortizationClaim> findLenientAmortizationClaims(LenientAmortizationClaimStore store, LenientAmortizationClaimQuery query) {
        return query.apply(store.list());
    }
}
