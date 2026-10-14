package com.acme.finance.closeops.elimination.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class EliminationProposalStores {
    private EliminationProposalStores() {}

    public static EliminationProposalStore newMemoryEliminationProposalStore() {
        return new MemoryEliminationProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static EliminationProposalStore newCachedEliminationProposalStore(EliminationProposalStore inner, int ttl, Clock clock) {
        return new CachedEliminationProposalStore(
                inner,
                Caches.<EliminationProposal>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<EliminationProposal> findEliminationProposals(EliminationProposalStore store, EliminationProposalQuery query) {
        return query.apply(store.list());
    }
}
