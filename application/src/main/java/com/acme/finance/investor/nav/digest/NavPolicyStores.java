package com.acme.finance.investor.nav.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NavPolicyStores {
    private NavPolicyStores() {}

    public static NavPolicyStore newMemoryNavPolicyStore() {
        return new MemoryNavPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static NavPolicyStore newCachedNavPolicyStore(NavPolicyStore inner, int ttl, Clock clock) {
        return new CachedNavPolicyStore(inner, Caches.<NavPolicy>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<NavPolicy> findNavPolicies(NavPolicyStore store, NavPolicyQuery query) {
        return query.apply(store.list());
    }
}
