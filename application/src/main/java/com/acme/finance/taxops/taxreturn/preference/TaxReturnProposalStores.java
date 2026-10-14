package com.acme.finance.taxops.taxreturn.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxReturnProposalStores {
    private TaxReturnProposalStores() {}

    public static TaxReturnProposalStore newMemoryTaxReturnProposalStore() {
        return new MemoryTaxReturnProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxReturnProposalStore newCachedTaxReturnProposalStore(TaxReturnProposalStore inner, int ttl, Clock clock) {
        return new CachedTaxReturnProposalStore(inner, Caches.<TaxReturnProposal>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<TaxReturnProposal> findTaxReturnProposals(TaxReturnProposalStore store, TaxReturnProposalQuery query) {
        return query.apply(store.list());
    }
}
