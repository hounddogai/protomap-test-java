package com.acme.finance.spendctl.spendlimit.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SpendLimitRecordStores {
    private SpendLimitRecordStores() {}

    public static SpendLimitRecordStore newMemorySpendLimitRecordStore() {
        return new MemorySpendLimitRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static SpendLimitRecordStore newCachedSpendLimitRecordStore(SpendLimitRecordStore inner, int ttl, Clock clock) {
        return new CachedSpendLimitRecordStore(inner, Caches.<SpendLimitRecord>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<SpendLimitRecord> findSpendLimitRecords(SpendLimitRecordStore store, SpendLimitRecordQuery query) {
        return query.apply(store.list());
    }
}
