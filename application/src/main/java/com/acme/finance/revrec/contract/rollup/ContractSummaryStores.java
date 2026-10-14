package com.acme.finance.revrec.contract.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ContractSummaryStores {
    private ContractSummaryStores() {}

    public static ContractSummaryStore newMemoryContractSummaryStore() {
        return new MemoryContractSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static ContractSummaryStore newCachedContractSummaryStore(ContractSummaryStore inner, int ttl, Clock clock) {
        return new CachedContractSummaryStore(inner, Caches.<ContractSummary>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ContractSummary> findContractSummaries(ContractSummaryStore store, ContractSummaryQuery query) {
        return query.apply(store.list());
    }
}
