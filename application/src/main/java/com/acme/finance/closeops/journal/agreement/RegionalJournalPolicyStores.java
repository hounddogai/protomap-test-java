package com.acme.finance.closeops.journal.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalJournalPolicyStores {
    private RegionalJournalPolicyStores() {}

    public static RegionalJournalPolicyStore newMemoryRegionalJournalPolicyStore() {
        return new MemoryRegionalJournalPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalJournalPolicyStore newCachedRegionalJournalPolicyStore(RegionalJournalPolicyStore inner, int ttl, Clock clock) {
        return new CachedRegionalJournalPolicyStore(
                inner,
                Caches.<RegionalJournalPolicy>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<RegionalJournalPolicy> findRegionalJournalPolicies(RegionalJournalPolicyStore store, RegionalJournalPolicyQuery query) {
        return query.apply(store.list());
    }
}
