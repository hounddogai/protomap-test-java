package com.acme.finance.regreport.statutoryreturn.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StatutoryReturnProposalStores {
    private StatutoryReturnProposalStores() {}

    public static StatutoryReturnProposalStore newMemoryStatutoryReturnProposalStore() {
        return new MemoryStatutoryReturnProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static StatutoryReturnProposalStore newCachedStatutoryReturnProposalStore(StatutoryReturnProposalStore inner, int ttl, Clock clock) {
        return new CachedStatutoryReturnProposalStore(
                inner,
                Caches.<StatutoryReturnProposal>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<StatutoryReturnProposal> findStatutoryReturnProposals(StatutoryReturnProposalStore store, StatutoryReturnProposalQuery query) {
        return query.apply(store.list());
    }
}
