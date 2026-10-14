package com.acme.finance.leasing.renewal.renewalproposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalRenewalProposalStores {
    private GlobalRenewalProposalStores() {}

    public static GlobalRenewalProposalStore newMemoryGlobalRenewalProposalStore() {
        return new MemoryGlobalRenewalProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalRenewalProposalStore newCachedGlobalRenewalProposalStore(GlobalRenewalProposalStore inner, int ttl, Clock clock) {
        return new CachedGlobalRenewalProposalStore(
                inner,
                Caches.<GlobalRenewalProposal>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<GlobalRenewalProposal> findGlobalRenewalProposals(GlobalRenewalProposalStore store, GlobalRenewalProposalQuery query) {
        return query.apply(store.list());
    }
}
