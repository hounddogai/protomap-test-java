package com.acme.finance.credit.creditline.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalCreditLineTargetStores {
    private GlobalCreditLineTargetStores() {}

    public static GlobalCreditLineTargetStore newMemoryGlobalCreditLineTargetStore() {
        return new MemoryGlobalCreditLineTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalCreditLineTargetStore newCachedGlobalCreditLineTargetStore(GlobalCreditLineTargetStore inner, int ttl, Clock clock) {
        return new CachedGlobalCreditLineTargetStore(
                inner,
                Caches.<GlobalCreditLineTarget>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<GlobalCreditLineTarget> findGlobalCreditLineTargets(GlobalCreditLineTargetStore store, GlobalCreditLineTargetQuery query) {
        return query.apply(store.list());
    }
}
