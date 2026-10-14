package com.acme.finance.cashmgmt.sweep.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SweepProposalStores {
    private SweepProposalStores() {}

    public static SweepProposalStore newMemorySweepProposalStore() {
        return new MemorySweepProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static SweepProposalStore newCachedSweepProposalStore(SweepProposalStore inner, int ttl, Clock clock) {
        return new CachedSweepProposalStore(inner, Caches.<SweepProposal>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<SweepProposal> findSweepProposals(SweepProposalStore store, SweepProposalQuery query) {
        return query.apply(store.list());
    }
}
