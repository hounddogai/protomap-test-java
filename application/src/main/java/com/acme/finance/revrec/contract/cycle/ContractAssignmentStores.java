package com.acme.finance.revrec.contract.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ContractAssignmentStores {
    private ContractAssignmentStores() {}

    public static ContractAssignmentStore newMemoryContractAssignmentStore() {
        return new MemoryContractAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static ContractAssignmentStore newCachedContractAssignmentStore(ContractAssignmentStore inner, int ttl, Clock clock) {
        return new CachedContractAssignmentStore(inner, Caches.<ContractAssignment>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ContractAssignment> findContractAssignments(ContractAssignmentStore store, ContractAssignmentQuery query) {
        return query.apply(store.list());
    }
}
