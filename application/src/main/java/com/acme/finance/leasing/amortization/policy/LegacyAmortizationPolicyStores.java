package com.acme.finance.leasing.amortization.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyAmortizationPolicyStores {
    private LegacyAmortizationPolicyStores() {}

    public static LegacyAmortizationPolicyStore newMemoryLegacyAmortizationPolicyStore() {
        return new MemoryLegacyAmortizationPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyAmortizationPolicyStore newCachedLegacyAmortizationPolicyStore(LegacyAmortizationPolicyStore inner, int ttl, Clock clock) {
        return new CachedLegacyAmortizationPolicyStore(
                inner,
                Caches.<LegacyAmortizationPolicy>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<LegacyAmortizationPolicy> findLegacyAmortizationPolicies(LegacyAmortizationPolicyStore store, LegacyAmortizationPolicyQuery query) {
        return query.apply(store.list());
    }
}
