package com.acme.finance.revrec.schedule.defaultschedulenotice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalScheduleNoticeStores {
    private SeasonalScheduleNoticeStores() {}

    public static SeasonalScheduleNoticeStore newMemorySeasonalScheduleNoticeStore() {
        return new MemorySeasonalScheduleNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalScheduleNoticeStore newCachedSeasonalScheduleNoticeStore(SeasonalScheduleNoticeStore inner, int ttl, Clock clock) {
        return new CachedSeasonalScheduleNoticeStore(
                inner,
                Caches.<SeasonalScheduleNotice>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalScheduleNotice> findSeasonalScheduleNotices(SeasonalScheduleNoticeStore store, SeasonalScheduleNoticeQuery query) {
        return query.apply(store.list());
    }
}
