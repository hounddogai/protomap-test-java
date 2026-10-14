package com.acme.finance.closeops.journal.journalpolicy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedJournalPolicyStores {
    private WeightedJournalPolicyStores() {}

    public static WeightedJournalPolicyStore newMemoryWeightedJournalPolicyStore() {
        return new MemoryWeightedJournalPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedJournalPolicyStore newCachedWeightedJournalPolicyStore(WeightedJournalPolicyStore inner, int ttl, Clock clock) {
        return new CachedWeightedJournalPolicyStore(
                inner,
                Caches.<WeightedJournalPolicy>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<WeightedJournalPolicy> findWeightedJournalPolicies(WeightedJournalPolicyStore store, WeightedJournalPolicyQuery query) {
        return query.apply(store.list());
    }
}
