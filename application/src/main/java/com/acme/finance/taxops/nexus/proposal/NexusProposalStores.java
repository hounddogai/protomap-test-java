package com.acme.finance.taxops.nexus.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NexusProposalStores {
    private NexusProposalStores() {}

    public static NexusProposalStore newMemoryNexusProposalStore() {
        return new MemoryNexusProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static NexusProposalStore newCachedNexusProposalStore(NexusProposalStore inner, int ttl, Clock clock) {
        return new CachedNexusProposalStore(inner, Caches.<NexusProposal>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<NexusProposal> findNexusProposals(NexusProposalStore store, NexusProposalQuery query) {
        return query.apply(store.list());
    }
}
