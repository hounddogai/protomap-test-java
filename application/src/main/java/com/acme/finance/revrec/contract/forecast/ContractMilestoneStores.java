package com.acme.finance.revrec.contract.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ContractMilestoneStores {
    private ContractMilestoneStores() {}

    public static ContractMilestoneStore newMemoryContractMilestoneStore() {
        return new MemoryContractMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static ContractMilestoneStore newCachedContractMilestoneStore(ContractMilestoneStore inner, int ttl, Clock clock) {
        return new CachedContractMilestoneStore(inner, Caches.<ContractMilestone>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<ContractMilestone> findContractMilestones(ContractMilestoneStore store, ContractMilestoneQuery query) {
        return query.apply(store.list());
    }
}
