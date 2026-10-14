package com.acme.finance.revrec.schedule.pendingschedulebatch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduleProposalStores {
    private ScheduleProposalStores() {}

    public static ScheduleProposalStore newMemoryScheduleProposalStore() {
        return new MemoryScheduleProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduleProposalStore newCachedScheduleProposalStore(ScheduleProposalStore inner, int ttl, Clock clock) {
        return new CachedScheduleProposalStore(inner, Caches.<ScheduleProposal>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ScheduleProposal> findScheduleProposals(ScheduleProposalStore store, ScheduleProposalQuery query) {
        return query.apply(store.list());
    }
}
