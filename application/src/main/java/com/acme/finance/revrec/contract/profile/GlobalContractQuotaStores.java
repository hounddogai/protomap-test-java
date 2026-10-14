package com.acme.finance.revrec.contract.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalContractQuotaStores {
    private GlobalContractQuotaStores() {}

    public static GlobalContractQuotaStore newMemoryGlobalContractQuotaStore() {
        return new MemoryGlobalContractQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalContractQuotaStore newCachedGlobalContractQuotaStore(GlobalContractQuotaStore inner, int ttl, Clock clock) {
        return new CachedGlobalContractQuotaStore(
                inner,
                Caches.<GlobalContractQuota>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<GlobalContractQuota> findGlobalContractQuotas(GlobalContractQuotaStore store, GlobalContractQuotaQuery query) {
        return query.apply(store.list());
    }
}
