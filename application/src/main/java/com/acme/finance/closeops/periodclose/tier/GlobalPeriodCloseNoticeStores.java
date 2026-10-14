package com.acme.finance.closeops.periodclose.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalPeriodCloseNoticeStores {
    private GlobalPeriodCloseNoticeStores() {}

    public static GlobalPeriodCloseNoticeStore newMemoryGlobalPeriodCloseNoticeStore() {
        return new MemoryGlobalPeriodCloseNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalPeriodCloseNoticeStore newCachedGlobalPeriodCloseNoticeStore(GlobalPeriodCloseNoticeStore inner, int ttl, Clock clock) {
        return new CachedGlobalPeriodCloseNoticeStore(
                inner,
                Caches.<GlobalPeriodCloseNotice>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<GlobalPeriodCloseNotice> findGlobalPeriodCloseNotices(GlobalPeriodCloseNoticeStore store, GlobalPeriodCloseNoticeQuery query) {
        return query.apply(store.list());
    }
}
