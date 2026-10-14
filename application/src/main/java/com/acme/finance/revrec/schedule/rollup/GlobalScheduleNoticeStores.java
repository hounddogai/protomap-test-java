package com.acme.finance.revrec.schedule.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalScheduleNoticeStores {
    private GlobalScheduleNoticeStores() {}

    public static GlobalScheduleNoticeStore newMemoryGlobalScheduleNoticeStore() {
        return new MemoryGlobalScheduleNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalScheduleNoticeStore newCachedGlobalScheduleNoticeStore(GlobalScheduleNoticeStore inner, int ttl, Clock clock) {
        return new CachedGlobalScheduleNoticeStore(
                inner,
                Caches.<GlobalScheduleNotice>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<GlobalScheduleNotice> findGlobalScheduleNotices(GlobalScheduleNoticeStore store, GlobalScheduleNoticeQuery query) {
        return query.apply(store.list());
    }
}
