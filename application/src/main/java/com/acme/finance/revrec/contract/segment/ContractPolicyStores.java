package com.acme.finance.revrec.contract.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ContractPolicyStores {
    private ContractPolicyStores() {}

    public static ContractPolicyStore newMemoryContractPolicyStore() {
        return new MemoryContractPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static ContractPolicyStore newCachedContractPolicyStore(ContractPolicyStore inner, int ttl, Clock clock) {
        return new CachedContractPolicyStore(inner, Caches.<ContractPolicy>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ContractPolicy> findContractPolicies(ContractPolicyStore store, ContractPolicyQuery query) {
        return query.apply(store.list());
    }
}
