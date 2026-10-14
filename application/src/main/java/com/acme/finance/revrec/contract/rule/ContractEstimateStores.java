package com.acme.finance.revrec.contract.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ContractEstimateStores {
    private ContractEstimateStores() {}

    public static ContractEstimateStore newMemoryContractEstimateStore() {
        return new MemoryContractEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static ContractEstimateStore newCachedContractEstimateStore(ContractEstimateStore inner, int ttl, Clock clock) {
        return new CachedContractEstimateStore(inner, Caches.<ContractEstimate>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<ContractEstimate> findContractEstimates(ContractEstimateStore store, ContractEstimateQuery query) {
        return query.apply(store.list());
    }
}
