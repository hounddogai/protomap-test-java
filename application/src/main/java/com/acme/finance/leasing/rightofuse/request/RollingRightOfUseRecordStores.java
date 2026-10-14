package com.acme.finance.leasing.rightofuse.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingRightOfUseRecordStores {
    private RollingRightOfUseRecordStores() {}

    public static RollingRightOfUseRecordStore newMemoryRollingRightOfUseRecordStore() {
        return new MemoryRollingRightOfUseRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingRightOfUseRecordStore newCachedRollingRightOfUseRecordStore(RollingRightOfUseRecordStore inner, int ttl, Clock clock) {
        return new CachedRollingRightOfUseRecordStore(
                inner,
                Caches.<RollingRightOfUseRecord>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<RollingRightOfUseRecord> findRollingRightOfUseRecords(RollingRightOfUseRecordStore store, RollingRightOfUseRecordQuery query) {
        return query.apply(store.list());
    }
}
