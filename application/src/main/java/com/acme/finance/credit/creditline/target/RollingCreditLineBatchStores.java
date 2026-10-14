package com.acme.finance.credit.creditline.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingCreditLineBatchStores {
    private RollingCreditLineBatchStores() {}

    public static RollingCreditLineBatchStore newMemoryRollingCreditLineBatchStore() {
        return new MemoryRollingCreditLineBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingCreditLineBatchStore newCachedRollingCreditLineBatchStore(RollingCreditLineBatchStore inner, int ttl, Clock clock) {
        return new CachedRollingCreditLineBatchStore(
                inner,
                Caches.<RollingCreditLineBatch>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<RollingCreditLineBatch> findRollingCreditLineBatches(RollingCreditLineBatchStore store, RollingCreditLineBatchQuery query) {
        return query.apply(store.list());
    }
}
