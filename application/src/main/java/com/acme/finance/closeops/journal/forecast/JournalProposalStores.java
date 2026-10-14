package com.acme.finance.closeops.journal.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class JournalProposalStores {
    private JournalProposalStores() {}

    public static JournalProposalStore newMemoryJournalProposalStore() {
        return new MemoryJournalProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static JournalProposalStore newCachedJournalProposalStore(JournalProposalStore inner, int ttl, Clock clock) {
        return new CachedJournalProposalStore(inner, Caches.<JournalProposal>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<JournalProposal> findJournalProposals(JournalProposalStore store, JournalProposalQuery query) {
        return query.apply(store.list());
    }
}
