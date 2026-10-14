package com.acme.finance.investor.nav.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredNavProposalStores {
    private TieredNavProposalStores() {}

    public static TieredNavProposalStore newMemoryTieredNavProposalStore() {
        return new MemoryTieredNavProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredNavProposalStore newCachedTieredNavProposalStore(TieredNavProposalStore inner, int ttl, Clock clock) {
        return new CachedTieredNavProposalStore(inner, Caches.<TieredNavProposal>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<TieredNavProposal> findTieredNavProposals(TieredNavProposalStore store, TieredNavProposalQuery query) {
        return query.apply(store.list());
    }
}
