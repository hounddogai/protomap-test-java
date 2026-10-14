package com.acme.finance.revrec.standaloneprice.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultStandalonePriceProposalStores {
    private DefaultStandalonePriceProposalStores() {}

    public static DefaultStandalonePriceProposalStore newMemoryDefaultStandalonePriceProposalStore() {
        return new MemoryDefaultStandalonePriceProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultStandalonePriceProposalStore newCachedDefaultStandalonePriceProposalStore(DefaultStandalonePriceProposalStore inner, int ttl, Clock clock) {
        return new CachedDefaultStandalonePriceProposalStore(
                inner,
                Caches.<DefaultStandalonePriceProposal>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<DefaultStandalonePriceProposal> findDefaultStandalonePriceProposals(DefaultStandalonePriceProposalStore store, DefaultStandalonePriceProposalQuery query) {
        return query.apply(store.list());
    }
}
