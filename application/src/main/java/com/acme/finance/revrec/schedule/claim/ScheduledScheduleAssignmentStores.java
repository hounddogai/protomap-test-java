package com.acme.finance.revrec.schedule.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledScheduleAssignmentStores {
    private ScheduledScheduleAssignmentStores() {}

    public static ScheduledScheduleAssignmentStore newMemoryScheduledScheduleAssignmentStore() {
        return new MemoryScheduledScheduleAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledScheduleAssignmentStore newCachedScheduledScheduleAssignmentStore(ScheduledScheduleAssignmentStore inner, int ttl, Clock clock) {
        return new CachedScheduledScheduleAssignmentStore(
                inner,
                Caches.<ScheduledScheduleAssignment>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledScheduleAssignment> findScheduledScheduleAssignments(ScheduledScheduleAssignmentStore store, ScheduledScheduleAssignmentQuery query) {
        return query.apply(store.list());
    }
}
