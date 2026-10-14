package com.acme.finance.revrec.contract.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ContractWindowStores {
    private ContractWindowStores() {}

    public static ContractWindowStore newMemoryContractWindowStore() {
        return new MemoryContractWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static ContractWindowStore newCachedContractWindowStore(ContractWindowStore inner, int ttl, Clock clock) {
        return new CachedContractWindowStore(inner, Caches.<ContractWindow>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ContractWindow> findContractWindows(ContractWindowStore store, ContractWindowQuery query) {
        return query.apply(store.list());
    }
}
