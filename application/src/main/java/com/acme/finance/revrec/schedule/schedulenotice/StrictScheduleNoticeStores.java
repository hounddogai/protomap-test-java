package com.acme.finance.revrec.schedule.schedulenotice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictScheduleNoticeStores {
    private StrictScheduleNoticeStores() {}

    public static StrictScheduleNoticeStore newMemoryStrictScheduleNoticeStore() {
        return new MemoryStrictScheduleNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictScheduleNoticeStore newCachedStrictScheduleNoticeStore(StrictScheduleNoticeStore inner, int ttl, Clock clock) {
        return new CachedStrictScheduleNoticeStore(
                inner,
                Caches.<StrictScheduleNotice>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<StrictScheduleNotice> findStrictScheduleNotices(StrictScheduleNoticeStore store, StrictScheduleNoticeQuery query) {
        return query.apply(store.list());
    }
}
