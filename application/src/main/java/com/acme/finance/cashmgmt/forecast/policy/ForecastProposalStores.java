package com.acme.finance.cashmgmt.forecast.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ForecastProposalStores {
    private ForecastProposalStores() {}

    public static ForecastProposalStore newMemoryForecastProposalStore() {
        return new MemoryForecastProposalStore(new HashMap<>(), new ArrayList<>());
    }

    public static ForecastProposalStore newCachedForecastProposalStore(ForecastProposalStore inner, int ttl, Clock clock) {
        return new CachedForecastProposalStore(inner, Caches.<ForecastProposal>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<ForecastProposal> findForecastProposals(ForecastProposalStore store, ForecastProposalQuery query) {
        return query.apply(store.list());
    }
}
