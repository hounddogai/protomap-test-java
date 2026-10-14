package com.acme.finance.credit.limitbreach.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LimitBreachProposalStores {
    private LimitBreachProposalStores() {}

    public static LimitBreachProposalStore newMemoryLimitBreachProposalStore() {
        return new MemoryLimitBreachProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static LimitBreachProposalStore newCachedLimitBreachProposalStore(LimitBreachProposalStore inner, int ttl, Clock clock) {
        return new CachedLimitBreachProposalStore(
                inner,
                Caches.<LimitBreachProposal>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<LimitBreachProposal> findLimitBreachProposals(LimitBreachProposalStore store, LimitBreachProposalQuery query) {
        return query.apply(store.list());
    }
}
