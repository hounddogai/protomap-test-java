package com.acme.finance.spendctl.policybreach.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PolicyBreachRecordStores {
    private PolicyBreachRecordStores() {}

    public static PolicyBreachRecordStore newMemoryPolicyBreachRecordStore() {
        return new MemoryPolicyBreachRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static PolicyBreachRecordStore newCachedPolicyBreachRecordStore(PolicyBreachRecordStore inner, int ttl, Clock clock) {
        return new CachedPolicyBreachRecordStore(inner, Caches.<PolicyBreachRecord>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<PolicyBreachRecord> findPolicyBreachRecords(PolicyBreachRecordStore store, PolicyBreachRecordQuery query) {
        return query.apply(store.list());
    }
}
