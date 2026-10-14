package com.acme.finance.leasing.rightofuse.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RightOfUseRecordStores {
    private RightOfUseRecordStores() {}

    public static RightOfUseRecordStore newMemoryRightOfUseRecordStore() {
        return new MemoryRightOfUseRecordStore(new HashMap<>(), new ArrayList<>());
    }

    public static RightOfUseRecordStore newCachedRightOfUseRecordStore(RightOfUseRecordStore inner, int ttl, Clock clock) {
        return new CachedRightOfUseRecordStore(inner, Caches.<RightOfUseRecord>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<RightOfUseRecord> findRightOfUseRecords(RightOfUseRecordStore store, RightOfUseRecordQuery query) {
        return query.apply(store.list());
    }
}
