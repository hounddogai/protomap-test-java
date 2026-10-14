package com.acme.finance.revrec.contract.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ContractCheckpointStores {
    private ContractCheckpointStores() {}

    public static ContractCheckpointStore newMemoryContractCheckpointStore() {
        return new MemoryContractCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static ContractCheckpointStore newCachedContractCheckpointStore(ContractCheckpointStore inner, int ttl, Clock clock) {
        return new CachedContractCheckpointStore(inner, Caches.<ContractCheckpoint>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ContractCheckpoint> findContractCheckpoints(ContractCheckpointStore store, ContractCheckpointQuery query) {
        return query.apply(store.list());
    }
}
