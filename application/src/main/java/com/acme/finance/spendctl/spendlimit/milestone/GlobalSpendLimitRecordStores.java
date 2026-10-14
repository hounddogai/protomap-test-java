package com.acme.finance.spendctl.spendlimit.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalSpendLimitRecordStores {
    private GlobalSpendLimitRecordStores() {}

    public static GlobalSpendLimitRecordStore newMemoryGlobalSpendLimitRecordStore() {
        return new MemoryGlobalSpendLimitRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalSpendLimitRecordStore newCachedGlobalSpendLimitRecordStore(GlobalSpendLimitRecordStore inner, int ttl, Clock clock) {
        return new CachedGlobalSpendLimitRecordStore(
                inner,
                Caches.<GlobalSpendLimitRecord>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<GlobalSpendLimitRecord> findGlobalSpendLimitRecords(GlobalSpendLimitRecordStore store, GlobalSpendLimitRecordQuery query) {
        return query.apply(store.list());
    }
}
