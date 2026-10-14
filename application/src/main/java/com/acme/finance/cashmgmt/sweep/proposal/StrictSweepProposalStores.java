package com.acme.finance.cashmgmt.sweep.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictSweepProposalStores {
    private StrictSweepProposalStores() {}

    public static StrictSweepProposalStore newMemoryStrictSweepProposalStore() {
        return new MemoryStrictSweepProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictSweepProposalStore newCachedStrictSweepProposalStore(StrictSweepProposalStore inner, int ttl, Clock clock) {
        return new CachedStrictSweepProposalStore(inner, Caches.<StrictSweepProposal>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<StrictSweepProposal> findStrictSweepProposals(StrictSweepProposalStore store, StrictSweepProposalQuery query) {
        return query.apply(store.list());
    }
}
