package com.acme.finance.leasing.amortization.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredAmortizationClaimStores {
    private TieredAmortizationClaimStores() {}

    public static TieredAmortizationClaimStore newMemoryTieredAmortizationClaimStore() {
        return new MemoryTieredAmortizationClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredAmortizationClaimStore newCachedTieredAmortizationClaimStore(TieredAmortizationClaimStore inner, int ttl, Clock clock) {
        return new CachedTieredAmortizationClaimStore(
                inner,
                Caches.<TieredAmortizationClaim>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<TieredAmortizationClaim> findTieredAmortizationClaims(TieredAmortizationClaimStore store, TieredAmortizationClaimQuery query) {
        return query.apply(store.list());
    }
}
