package com.acme.finance.regreport.filing.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingPolicyStores {
    private FilingPolicyStores() {}

    public static FilingPolicyStore newMemoryFilingPolicyStore() {
        return new MemoryFilingPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingPolicyStore newCachedFilingPolicyStore(FilingPolicyStore inner, int ttl, Clock clock) {
        return new CachedFilingPolicyStore(inner, Caches.<FilingPolicy>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<FilingPolicy> findFilingPolicies(FilingPolicyStore store, FilingPolicyQuery query) {
        return query.apply(store.list());
    }
}
