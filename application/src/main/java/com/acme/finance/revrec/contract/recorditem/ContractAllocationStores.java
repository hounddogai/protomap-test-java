package com.acme.finance.revrec.contract.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ContractAllocationStores {
    private ContractAllocationStores() {}

    public static ContractAllocationStore newMemoryContractAllocationStore() {
        return new MemoryContractAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static ContractAllocationStore newCachedContractAllocationStore(ContractAllocationStore inner, int ttl, Clock clock) {
        return new CachedContractAllocationStore(inner, Caches.<ContractAllocation>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ContractAllocation> findContractAllocations(ContractAllocationStore store, ContractAllocationQuery query) {
        return query.apply(store.list());
    }
}
