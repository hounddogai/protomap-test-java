package com.acme.finance.revrec.contract.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ContractAdjustmentStores {
    private ContractAdjustmentStores() {}

    public static ContractAdjustmentStore newMemoryContractAdjustmentStore() {
        return new MemoryContractAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static ContractAdjustmentStore newCachedContractAdjustmentStore(ContractAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedContractAdjustmentStore(inner, Caches.<ContractAdjustment>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ContractAdjustment> findContractAdjustments(ContractAdjustmentStore store, ContractAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
