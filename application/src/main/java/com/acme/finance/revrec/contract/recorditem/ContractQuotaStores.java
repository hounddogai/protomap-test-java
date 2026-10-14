package com.acme.finance.revrec.contract.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ContractQuotaStores {
    private ContractQuotaStores() {}

    public static ContractQuotaStore newMemoryContractQuotaStore() {
        return new MemoryContractQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static ContractQuotaStore newCachedContractQuotaStore(ContractQuotaStore inner, int ttl, Clock clock) {
        return new CachedContractQuotaStore(inner, Caches.<ContractQuota>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ContractQuota> findContractQuotas(ContractQuotaStore store, ContractQuotaQuery query) {
        return query.apply(store.list());
    }
}
