package com.acme.finance.closeops.journal.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class JournalScheduleStores {
    private JournalScheduleStores() {}

    public static JournalScheduleStore newMemoryJournalScheduleStore() {
        return new MemoryJournalScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static JournalScheduleStore newCachedJournalScheduleStore(JournalScheduleStore inner, int ttl, Clock clock) {
        return new CachedJournalScheduleStore(inner, Caches.<JournalSchedule>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<JournalSchedule> findJournalSchedules(JournalScheduleStore store, JournalScheduleQuery query) {
        return query.apply(store.list());
    }
}
