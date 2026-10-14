package com.acme.finance.revrec.contract.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ContractBundleStores {
    private ContractBundleStores() {}

    public static ContractBundleStore newMemoryContractBundleStore() {
        return new MemoryContractBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ContractBundleStore newCachedContractBundleStore(ContractBundleStore inner, int ttl, Clock clock) {
        return new CachedContractBundleStore(inner, Caches.<ContractBundle>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ContractBundle> findContractBundles(ContractBundleStore store, ContractBundleQuery query) {
        return query.apply(store.list());
    }
}
