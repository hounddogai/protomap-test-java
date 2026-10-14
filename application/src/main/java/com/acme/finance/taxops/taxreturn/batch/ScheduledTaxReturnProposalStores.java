package com.acme.finance.taxops.taxreturn.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledTaxReturnProposalStores {
    private ScheduledTaxReturnProposalStores() {}

    public static ScheduledTaxReturnProposalStore newMemoryScheduledTaxReturnProposalStore() {
        return new MemoryScheduledTaxReturnProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledTaxReturnProposalStore newCachedScheduledTaxReturnProposalStore(ScheduledTaxReturnProposalStore inner, int ttl, Clock clock) {
        return new CachedScheduledTaxReturnProposalStore(
                inner,
                Caches.<ScheduledTaxReturnProposal>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledTaxReturnProposal> findScheduledTaxReturnProposals(ScheduledTaxReturnProposalStore store, ScheduledTaxReturnProposalQuery query) {
        return query.apply(store.list());
    }
}
