package com.acme.finance.closeops.consolidation.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ConsolidationProposalStores {
    private ConsolidationProposalStores() {}

    public static ConsolidationProposalStore newMemoryConsolidationProposalStore() {
        return new MemoryConsolidationProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static ConsolidationProposalStore newCachedConsolidationProposalStore(ConsolidationProposalStore inner, int ttl, Clock clock) {
        return new CachedConsolidationProposalStore(
                inner,
                Caches.<ConsolidationProposal>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ConsolidationProposal> findConsolidationProposals(ConsolidationProposalStore store, ConsolidationProposalQuery query) {
        return query.apply(store.list());
    }
}
