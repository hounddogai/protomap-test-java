package com.acme.finance.revrec.contract.contractagreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ContractMetricStores {
    private ContractMetricStores() {}

    public static ContractMetricStore newMemoryContractMetricStore() {
        return new MemoryContractMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static ContractMetricStore newCachedContractMetricStore(ContractMetricStore inner, int ttl, Clock clock) {
        return new CachedContractMetricStore(inner, Caches.<ContractMetric>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ContractMetric> findContractMetrics(ContractMetricStore store, ContractMetricQuery query) {
        return query.apply(store.list());
    }
}
