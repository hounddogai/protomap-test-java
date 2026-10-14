package com.acme.finance.regreport.submission.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SubmissionScheduleStores {
    private SubmissionScheduleStores() {}

    public static SubmissionScheduleStore newMemorySubmissionScheduleStore() {
        return new MemorySubmissionScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static SubmissionScheduleStore newCachedSubmissionScheduleStore(SubmissionScheduleStore inner, int ttl, Clock clock) {
        return new CachedSubmissionScheduleStore(inner, Caches.<SubmissionSchedule>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<SubmissionSchedule> findSubmissionSchedules(SubmissionScheduleStore store, SubmissionScheduleQuery query) {
        return query.apply(store.list());
    }
}
