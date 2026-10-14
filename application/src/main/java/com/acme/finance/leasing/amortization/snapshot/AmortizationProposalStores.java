package com.acme.finance.leasing.amortization.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AmortizationProposalStores {
    private AmortizationProposalStores() {}

    public static AmortizationProposalStore newMemoryAmortizationProposalStore() {
        return new MemoryAmortizationProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static AmortizationProposalStore newCachedAmortizationProposalStore(AmortizationProposalStore inner, int ttl, Clock clock) {
        return new CachedAmortizationProposalStore(
                inner,
                Caches.<AmortizationProposal>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<AmortizationProposal> findAmortizationProposals(AmortizationProposalStore store, AmortizationProposalQuery query) {
        return query.apply(store.list());
    }
}
