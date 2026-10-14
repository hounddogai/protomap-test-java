package com.acme.finance.revrec.contract.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ContractRollupStores {
    private ContractRollupStores() {}

    public static ContractRollupStore newMemoryContractRollupStore() {
        return new MemoryContractRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static ContractRollupStore newCachedContractRollupStore(ContractRollupStore inner, int ttl, Clock clock) {
        return new CachedContractRollupStore(inner, Caches.<ContractRollup>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ContractRollup> findContractRollups(ContractRollupStore store, ContractRollupQuery query) {
        return query.apply(store.list());
    }
}
