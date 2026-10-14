package com.acme.finance.closeops.journal.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackJournalPolicyStores {
    private FallbackJournalPolicyStores() {}

    public static FallbackJournalPolicyStore newMemoryFallbackJournalPolicyStore() {
        return new MemoryFallbackJournalPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackJournalPolicyStore newCachedFallbackJournalPolicyStore(FallbackJournalPolicyStore inner, int ttl, Clock clock) {
        return new CachedFallbackJournalPolicyStore(
                inner,
                Caches.<FallbackJournalPolicy>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<FallbackJournalPolicy> findFallbackJournalPolicies(FallbackJournalPolicyStore store, FallbackJournalPolicyQuery query) {
        return query.apply(store.list());
    }
}
