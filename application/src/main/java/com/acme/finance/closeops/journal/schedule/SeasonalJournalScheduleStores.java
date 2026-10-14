package com.acme.finance.closeops.journal.schedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalJournalScheduleStores {
    private SeasonalJournalScheduleStores() {}

    public static SeasonalJournalScheduleStore newMemorySeasonalJournalScheduleStore() {
        return new MemorySeasonalJournalScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalJournalScheduleStore newCachedSeasonalJournalScheduleStore(SeasonalJournalScheduleStore inner, int ttl, Clock clock) {
        return new CachedSeasonalJournalScheduleStore(
                inner,
                Caches.<SeasonalJournalSchedule>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalJournalSchedule> findSeasonalJournalSchedules(SeasonalJournalScheduleStore store, SeasonalJournalScheduleQuery query) {
        return query.apply(store.list());
    }
}
