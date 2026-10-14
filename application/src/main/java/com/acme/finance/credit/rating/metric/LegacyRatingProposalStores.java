package com.acme.finance.credit.rating.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyRatingProposalStores {
    private LegacyRatingProposalStores() {}

    public static LegacyRatingProposalStore newMemoryLegacyRatingProposalStore() {
        return new MemoryLegacyRatingProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyRatingProposalStore newCachedLegacyRatingProposalStore(LegacyRatingProposalStore inner, int ttl, Clock clock) {
        return new CachedLegacyRatingProposalStore(
                inner,
                Caches.<LegacyRatingProposal>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<LegacyRatingProposal> findLegacyRatingProposals(LegacyRatingProposalStore store, LegacyRatingProposalQuery query) {
        return query.apply(store.list());
    }
}
