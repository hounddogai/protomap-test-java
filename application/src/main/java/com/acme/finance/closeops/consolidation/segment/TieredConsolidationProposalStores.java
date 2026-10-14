package com.acme.finance.closeops.consolidation.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredConsolidationProposalStores {
    private TieredConsolidationProposalStores() {}

    public static TieredConsolidationProposalStore newMemoryTieredConsolidationProposalStore() {
        return new MemoryTieredConsolidationProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredConsolidationProposalStore newCachedTieredConsolidationProposalStore(TieredConsolidationProposalStore inner, int ttl, Clock clock) {
        return new CachedTieredConsolidationProposalStore(
                inner,
                Caches.<TieredConsolidationProposal>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<TieredConsolidationProposal> findTieredConsolidationProposals(TieredConsolidationProposalStore store, TieredConsolidationProposalQuery query) {
        return query.apply(store.list());
    }
}
