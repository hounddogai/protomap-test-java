package com.acme.finance.investor.nav.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictNavPolicyStores {
    private StrictNavPolicyStores() {}

    public static StrictNavPolicyStore newMemoryStrictNavPolicyStore() {
        return new MemoryStrictNavPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictNavPolicyStore newCachedStrictNavPolicyStore(StrictNavPolicyStore inner, int ttl, Clock clock) {
        return new CachedStrictNavPolicyStore(inner, Caches.<StrictNavPolicy>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<StrictNavPolicy> findStrictNavPolicies(StrictNavPolicyStore store, StrictNavPolicyQuery query) {
        return query.apply(store.list());
    }
}
