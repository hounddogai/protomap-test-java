package com.acme.finance.revrec.contract.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ContractExceptionStores {
    private ContractExceptionStores() {}

    public static ContractExceptionStore newMemoryContractExceptionStore() {
        return new MemoryContractExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static ContractExceptionStore newCachedContractExceptionStore(ContractExceptionStore inner, int ttl, Clock clock) {
        return new CachedContractExceptionStore(inner, Caches.<ContractException>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ContractException> findContractExceptions(ContractExceptionStore store, ContractExceptionQuery query) {
        return query.apply(store.list());
    }
}
