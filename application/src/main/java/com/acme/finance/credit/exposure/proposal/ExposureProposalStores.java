package com.acme.finance.credit.exposure.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ExposureProposalStores {
    private ExposureProposalStores() {}

    public static ExposureProposalStore newMemoryExposureProposalStore() {
        return new MemoryExposureProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static ExposureProposalStore newCachedExposureProposalStore(ExposureProposalStore inner, int ttl, Clock clock) {
        return new CachedExposureProposalStore(inner, Caches.<ExposureProposal>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ExposureProposal> findExposureProposals(ExposureProposalStore store, ExposureProposalQuery query) {
        return query.apply(store.list());
    }
}
