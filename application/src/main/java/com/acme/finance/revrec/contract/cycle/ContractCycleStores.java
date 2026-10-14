package com.acme.finance.revrec.contract.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ContractCycleStores {
    private ContractCycleStores() {}

    public static ContractCycleStore newMemoryContractCycleStore() {
        return new MemoryContractCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ContractCycleStore newCachedContractCycleStore(ContractCycleStore inner, int ttl, Clock clock) {
        return new CachedContractCycleStore(inner, Caches.<ContractCycle>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ContractCycle> findContractCycles(ContractCycleStore store, ContractCycleQuery query) {
        return query.apply(store.list());
    }
}
