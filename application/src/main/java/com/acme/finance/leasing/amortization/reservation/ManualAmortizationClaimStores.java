package com.acme.finance.leasing.amortization.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualAmortizationClaimStores {
    private ManualAmortizationClaimStores() {}

    public static ManualAmortizationClaimStore newMemoryManualAmortizationClaimStore() {
        return new MemoryManualAmortizationClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualAmortizationClaimStore newCachedManualAmortizationClaimStore(ManualAmortizationClaimStore inner, int ttl, Clock clock) {
        return new CachedManualAmortizationClaimStore(
                inner,
                Caches.<ManualAmortizationClaim>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ManualAmortizationClaim> findManualAmortizationClaims(ManualAmortizationClaimStore store, ManualAmortizationClaimQuery query) {
        return query.apply(store.list());
    }
}
