package com.acme.finance.closeops.elimination.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedEliminationProposalStores {
    private CappedEliminationProposalStores() {}

    public static CappedEliminationProposalStore newMemoryCappedEliminationProposalStore() {
        return new MemoryCappedEliminationProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedEliminationProposalStore newCachedCappedEliminationProposalStore(CappedEliminationProposalStore inner, int ttl, Clock clock) {
        return new CachedCappedEliminationProposalStore(
                inner,
                Caches.<CappedEliminationProposal>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<CappedEliminationProposal> findCappedEliminationProposals(CappedEliminationProposalStore store, CappedEliminationProposalQuery query) {
        return query.apply(store.list());
    }
}
