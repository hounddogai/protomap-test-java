package com.acme.finance.credit.limitbreach.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualLimitBreachProposalStores {
    private ManualLimitBreachProposalStores() {}

    public static ManualLimitBreachProposalStore newMemoryManualLimitBreachProposalStore() {
        return new MemoryManualLimitBreachProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualLimitBreachProposalStore newCachedManualLimitBreachProposalStore(ManualLimitBreachProposalStore inner, int ttl, Clock clock) {
        return new CachedManualLimitBreachProposalStore(
                inner,
                Caches.<ManualLimitBreachProposal>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ManualLimitBreachProposal> findManualLimitBreachProposals(ManualLimitBreachProposalStore store, ManualLimitBreachProposalQuery query) {
        return query.apply(store.list());
    }
}
