package com.acme.finance.leasing.lease.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultLeaseTargetStores {
    private DefaultLeaseTargetStores() {}

    public static DefaultLeaseTargetStore newMemoryDefaultLeaseTargetStore() {
        return new MemoryDefaultLeaseTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultLeaseTargetStore newCachedDefaultLeaseTargetStore(DefaultLeaseTargetStore inner, int ttl, Clock clock) {
        return new CachedDefaultLeaseTargetStore(inner, Caches.<DefaultLeaseTarget>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<DefaultLeaseTarget> findDefaultLeaseTargets(DefaultLeaseTargetStore store, DefaultLeaseTargetQuery query) {
        return query.apply(store.list());
    }
}
