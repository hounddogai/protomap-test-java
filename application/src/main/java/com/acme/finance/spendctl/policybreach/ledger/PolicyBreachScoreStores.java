package com.acme.finance.spendctl.policybreach.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PolicyBreachScoreStores {
    private PolicyBreachScoreStores() {}

    public static PolicyBreachScoreStore newMemoryPolicyBreachScoreStore() {
        return new MemoryPolicyBreachScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static PolicyBreachScoreStore newCachedPolicyBreachScoreStore(PolicyBreachScoreStore inner, int ttl, Clock clock) {
        return new CachedPolicyBreachScoreStore(inner, Caches.<PolicyBreachScore>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<PolicyBreachScore> findPolicyBreachScores(PolicyBreachScoreStore store, PolicyBreachScoreQuery query) {
        return query.apply(store.list());
    }
}
