package com.acme.finance.revrec.contract.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultContractGroupStores {
    private DefaultContractGroupStores() {}

    public static DefaultContractGroupStore newMemoryDefaultContractGroupStore() {
        return new MemoryDefaultContractGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultContractGroupStore newCachedDefaultContractGroupStore(DefaultContractGroupStore inner, int ttl, Clock clock) {
        return new CachedDefaultContractGroupStore(
                inner,
                Caches.<DefaultContractGroup>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<DefaultContractGroup> findDefaultContractGroups(DefaultContractGroupStore store, DefaultContractGroupQuery query) {
        return query.apply(store.list());
    }
}
