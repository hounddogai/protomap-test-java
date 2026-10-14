package com.acme.finance.investor.commitment.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryCommitmentRuleStores {
    private PrimaryCommitmentRuleStores() {}

    public static PrimaryCommitmentRuleStore newMemoryPrimaryCommitmentRuleStore() {
        return new MemoryPrimaryCommitmentRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryCommitmentRuleStore newCachedPrimaryCommitmentRuleStore(PrimaryCommitmentRuleStore inner, int ttl, Clock clock) {
        return new CachedPrimaryCommitmentRuleStore(
                inner,
                Caches.<PrimaryCommitmentRule>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryCommitmentRule> findPrimaryCommitmentRules(PrimaryCommitmentRuleStore store, PrimaryCommitmentRuleQuery query) {
        return query.apply(store.list());
    }
}
