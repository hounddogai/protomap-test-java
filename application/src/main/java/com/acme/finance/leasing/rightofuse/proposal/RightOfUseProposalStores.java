package com.acme.finance.leasing.rightofuse.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RightOfUseProposalStores {
    private RightOfUseProposalStores() {}

    public static RightOfUseProposalStore newMemoryRightOfUseProposalStore() {
        return new MemoryRightOfUseProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static RightOfUseProposalStore newCachedRightOfUseProposalStore(RightOfUseProposalStore inner, int ttl, Clock clock) {
        return new CachedRightOfUseProposalStore(inner, Caches.<RightOfUseProposal>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<RightOfUseProposal> findRightOfUseProposals(RightOfUseProposalStore store, RightOfUseProposalQuery query) {
        return query.apply(store.list());
    }
}
