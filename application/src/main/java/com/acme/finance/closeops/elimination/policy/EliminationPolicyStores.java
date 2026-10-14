package com.acme.finance.closeops.elimination.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class EliminationPolicyStores {
    private EliminationPolicyStores() {}

    public static EliminationPolicyStore newMemoryEliminationPolicyStore() {
        return new MemoryEliminationPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static EliminationPolicyStore newCachedEliminationPolicyStore(EliminationPolicyStore inner, int ttl, Clock clock) {
        return new CachedEliminationPolicyStore(inner, Caches.<EliminationPolicy>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<EliminationPolicy> findEliminationPolicies(EliminationPolicyStore store, EliminationPolicyQuery query) {
        return query.apply(store.list());
    }
}
