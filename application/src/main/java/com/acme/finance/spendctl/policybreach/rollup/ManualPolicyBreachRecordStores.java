package com.acme.finance.spendctl.policybreach.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualPolicyBreachRecordStores {
    private ManualPolicyBreachRecordStores() {}

    public static ManualPolicyBreachRecordStore newMemoryManualPolicyBreachRecordStore() {
        return new MemoryManualPolicyBreachRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualPolicyBreachRecordStore newCachedManualPolicyBreachRecordStore(ManualPolicyBreachRecordStore inner, int ttl, Clock clock) {
        return new CachedManualPolicyBreachRecordStore(
                inner,
                Caches.<ManualPolicyBreachRecord>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ManualPolicyBreachRecord> findManualPolicyBreachRecords(ManualPolicyBreachRecordStore store, ManualPolicyBreachRecordQuery query) {
        return query.apply(store.list());
    }
}
