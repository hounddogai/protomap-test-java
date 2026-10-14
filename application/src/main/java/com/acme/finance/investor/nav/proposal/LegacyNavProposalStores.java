package com.acme.finance.investor.nav.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyNavProposalStores {
    private LegacyNavProposalStores() {}

    public static LegacyNavProposalStore newMemoryLegacyNavProposalStore() {
        return new MemoryLegacyNavProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyNavProposalStore newCachedLegacyNavProposalStore(LegacyNavProposalStore inner, int ttl, Clock clock) {
        return new CachedLegacyNavProposalStore(inner, Caches.<LegacyNavProposal>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<LegacyNavProposal> findLegacyNavProposals(LegacyNavProposalStore store, LegacyNavProposalQuery query) {
        return query.apply(store.list());
    }
}
