package com.acme.finance.revrec.contract.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalContractSummaryStores {
    private GlobalContractSummaryStores() {}

    public static GlobalContractSummaryStore newMemoryGlobalContractSummaryStore() {
        return new MemoryGlobalContractSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalContractSummaryStore newCachedGlobalContractSummaryStore(GlobalContractSummaryStore inner, int ttl, Clock clock) {
        return new CachedGlobalContractSummaryStore(
                inner,
                Caches.<GlobalContractSummary>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<GlobalContractSummary> findGlobalContractSummaries(GlobalContractSummaryStore store, GlobalContractSummaryQuery query) {
        return query.apply(store.list());
    }
}
