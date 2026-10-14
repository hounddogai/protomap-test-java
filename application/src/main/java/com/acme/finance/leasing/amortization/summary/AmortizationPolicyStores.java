package com.acme.finance.leasing.amortization.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AmortizationPolicyStores {
    private AmortizationPolicyStores() {}

    public static AmortizationPolicyStore newMemoryAmortizationPolicyStore() {
        return new MemoryAmortizationPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static AmortizationPolicyStore newCachedAmortizationPolicyStore(AmortizationPolicyStore inner, int ttl, Clock clock) {
        return new CachedAmortizationPolicyStore(inner, Caches.<AmortizationPolicy>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<AmortizationPolicy> findAmortizationPolicies(AmortizationPolicyStore store, AmortizationPolicyQuery query) {
        return query.apply(store.list());
    }
}
