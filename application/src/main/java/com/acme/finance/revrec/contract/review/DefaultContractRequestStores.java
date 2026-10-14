package com.acme.finance.revrec.contract.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultContractRequestStores {
    private DefaultContractRequestStores() {}

    public static DefaultContractRequestStore newMemoryDefaultContractRequestStore() {
        return new MemoryDefaultContractRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultContractRequestStore newCachedDefaultContractRequestStore(DefaultContractRequestStore inner, int ttl, Clock clock) {
        return new CachedDefaultContractRequestStore(
                inner,
                Caches.<DefaultContractRequest>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<DefaultContractRequest> findDefaultContractRequests(DefaultContractRequestStore store, DefaultContractRequestQuery query) {
        return query.apply(store.list());
    }
}
