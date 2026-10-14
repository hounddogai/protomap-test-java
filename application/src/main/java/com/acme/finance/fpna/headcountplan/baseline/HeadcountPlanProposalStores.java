package com.acme.finance.fpna.headcountplan.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class HeadcountPlanProposalStores {
    private HeadcountPlanProposalStores() {}

    public static HeadcountPlanProposalStore newMemoryHeadcountPlanProposalStore() {
        return new MemoryHeadcountPlanProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static HeadcountPlanProposalStore newCachedHeadcountPlanProposalStore(HeadcountPlanProposalStore inner, int ttl, Clock clock) {
        return new CachedHeadcountPlanProposalStore(
                inner,
                Caches.<HeadcountPlanProposal>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<HeadcountPlanProposal> findHeadcountPlanProposals(HeadcountPlanProposalStore store, HeadcountPlanProposalQuery query) {
        return query.apply(store.list());
    }
}
