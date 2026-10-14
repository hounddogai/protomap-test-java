package com.acme.finance.revrec.billing.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BillingProposalStores {
    private BillingProposalStores() {}

    public static BillingProposalStore newMemoryBillingProposalStore() {
        return new MemoryBillingProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static BillingProposalStore newCachedBillingProposalStore(BillingProposalStore inner, int ttl, Clock clock) {
        return new CachedBillingProposalStore(inner, Caches.<BillingProposal>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<BillingProposal> findBillingProposals(BillingProposalStore store, BillingProposalQuery query) {
        return query.apply(store.list());
    }
}
