package com.acme.finance.cashmgmt.cashposition.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CashPositionPolicyStores {
    private CashPositionPolicyStores() {}

    public static CashPositionPolicyStore newMemoryCashPositionPolicyStore() {
        return new MemoryCashPositionPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static CashPositionPolicyStore newCachedCashPositionPolicyStore(CashPositionPolicyStore inner, int ttl, Clock clock) {
        return new CachedCashPositionPolicyStore(inner, Caches.<CashPositionPolicy>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<CashPositionPolicy> findCashPositionPolicies(CashPositionPolicyStore store, CashPositionPolicyQuery query) {
        return query.apply(store.list());
    }
}
