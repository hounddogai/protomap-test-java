package com.acme.finance.revrec.contract.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ContractTierStores {
    private ContractTierStores() {}

    public static ContractTierStore newMemoryContractTierStore() {
        return new MemoryContractTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static ContractTierStore newCachedContractTierStore(ContractTierStore inner, int ttl, Clock clock) {
        return new CachedContractTierStore(inner, Caches.<ContractTier>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ContractTier> findContractTiers(ContractTierStore store, ContractTierQuery query) {
        return query.apply(store.list());
    }
}
