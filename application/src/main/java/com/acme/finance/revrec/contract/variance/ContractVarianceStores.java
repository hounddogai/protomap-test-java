package com.acme.finance.revrec.contract.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ContractVarianceStores {
    private ContractVarianceStores() {}

    public static ContractVarianceStore newMemoryContractVarianceStore() {
        return new MemoryContractVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static ContractVarianceStore newCachedContractVarianceStore(ContractVarianceStore inner, int ttl, Clock clock) {
        return new CachedContractVarianceStore(inner, Caches.<ContractVariance>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ContractVariance> findContractVariances(ContractVarianceStore store, ContractVarianceQuery query) {
        return query.apply(store.list());
    }
}
