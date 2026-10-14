package com.acme.finance.revrec.contract.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ContractOverrideStores {
    private ContractOverrideStores() {}

    public static ContractOverrideStore newMemoryContractOverrideStore() {
        return new MemoryContractOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static ContractOverrideStore newCachedContractOverrideStore(ContractOverrideStore inner, int ttl, Clock clock) {
        return new CachedContractOverrideStore(inner, Caches.<ContractOverride>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ContractOverride> findContractOverrides(ContractOverrideStore store, ContractOverrideQuery query) {
        return query.apply(store.list());
    }
}
