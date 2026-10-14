package com.acme.finance.spendctl.policybreach.breachforecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PolicyBreachNoticeStores {
    private PolicyBreachNoticeStores() {}

    public static PolicyBreachNoticeStore newMemoryPolicyBreachNoticeStore() {
        return new MemoryPolicyBreachNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static PolicyBreachNoticeStore newCachedPolicyBreachNoticeStore(PolicyBreachNoticeStore inner, int ttl, Clock clock) {
        return new CachedPolicyBreachNoticeStore(inner, Caches.<PolicyBreachNotice>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<PolicyBreachNotice> findPolicyBreachNotices(PolicyBreachNoticeStore store, PolicyBreachNoticeQuery query) {
        return query.apply(store.list());
    }
}
