package com.acme.finance.investor.nav.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalNavPolicyStores {
    private RegionalNavPolicyStores() {}

    public static RegionalNavPolicyStore newMemoryRegionalNavPolicyStore() {
        return new MemoryRegionalNavPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalNavPolicyStore newCachedRegionalNavPolicyStore(RegionalNavPolicyStore inner, int ttl, Clock clock) {
        return new CachedRegionalNavPolicyStore(inner, Caches.<RegionalNavPolicy>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<RegionalNavPolicy> findRegionalNavPolicies(RegionalNavPolicyStore store, RegionalNavPolicyQuery query) {
        return query.apply(store.list());
    }
}
