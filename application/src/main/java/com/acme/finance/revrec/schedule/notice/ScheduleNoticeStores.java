package com.acme.finance.revrec.schedule.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduleNoticeStores {
    private ScheduleNoticeStores() {}

    public static ScheduleNoticeStore newMemoryScheduleNoticeStore() {
        return new MemoryScheduleNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduleNoticeStore newCachedScheduleNoticeStore(ScheduleNoticeStore inner, int ttl, Clock clock) {
        return new CachedScheduleNoticeStore(inner, Caches.<ScheduleNotice>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ScheduleNotice> findScheduleNotices(ScheduleNoticeStore store, ScheduleNoticeQuery query) {
        return query.apply(store.list());
    }
}
