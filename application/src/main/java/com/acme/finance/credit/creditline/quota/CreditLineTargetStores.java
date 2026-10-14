package com.acme.finance.credit.creditline.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CreditLineTargetStores {
    private CreditLineTargetStores() {}

    public static CreditLineTargetStore newMemoryCreditLineTargetStore() {
        return new MemoryCreditLineTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static CreditLineTargetStore newCachedCreditLineTargetStore(CreditLineTargetStore inner, int ttl, Clock clock) {
        return new CachedCreditLineTargetStore(inner, Caches.<CreditLineTarget>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<CreditLineTarget> findCreditLineTargets(CreditLineTargetStore store, CreditLineTargetQuery query) {
        return query.apply(store.list());
    }
}
