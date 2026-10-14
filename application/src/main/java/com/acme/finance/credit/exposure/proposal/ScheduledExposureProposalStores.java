package com.acme.finance.credit.exposure.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledExposureProposalStores {
    private ScheduledExposureProposalStores() {}

    public static ScheduledExposureProposalStore newMemoryScheduledExposureProposalStore() {
        return new MemoryScheduledExposureProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledExposureProposalStore newCachedScheduledExposureProposalStore(ScheduledExposureProposalStore inner, int ttl, Clock clock) {
        return new CachedScheduledExposureProposalStore(
                inner,
                Caches.<ScheduledExposureProposal>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledExposureProposal> findScheduledExposureProposals(ScheduledExposureProposalStore store, ScheduledExposureProposalQuery query) {
        return query.apply(store.list());
    }
}
