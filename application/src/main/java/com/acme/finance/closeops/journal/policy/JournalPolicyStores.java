package com.acme.finance.closeops.journal.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class JournalPolicyStores {
    private JournalPolicyStores() {}

    public static JournalPolicyStore newMemoryJournalPolicyStore() {
        return new MemoryJournalPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static JournalPolicyStore newCachedJournalPolicyStore(JournalPolicyStore inner, int ttl, Clock clock) {
        return new CachedJournalPolicyStore(inner, Caches.<JournalPolicy>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<JournalPolicy> findJournalPolicies(JournalPolicyStore store, JournalPolicyQuery query) {
        return query.apply(store.list());
    }
}
