package com.acme.finance.leasing.amortization.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AmortizationClaimStores {
    private AmortizationClaimStores() {}

    public static AmortizationClaimStore newMemoryAmortizationClaimStore() {
        return new MemoryAmortizationClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static AmortizationClaimStore newCachedAmortizationClaimStore(AmortizationClaimStore inner, int ttl, Clock clock) {
        return new CachedAmortizationClaimStore(inner, Caches.<AmortizationClaim>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<AmortizationClaim> findAmortizationClaims(AmortizationClaimStore store, AmortizationClaimQuery query) {
        return query.apply(store.list());
    }
}
