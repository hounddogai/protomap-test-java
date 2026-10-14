package com.acme.finance.regreport.submission.exception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledSubmissionProfileStores {
    private ScheduledSubmissionProfileStores() {}

    public static ScheduledSubmissionProfileStore newMemoryScheduledSubmissionProfileStore() {
        return new MemoryScheduledSubmissionProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledSubmissionProfileStore newCachedScheduledSubmissionProfileStore(ScheduledSubmissionProfileStore inner, int ttl, Clock clock) {
        return new CachedScheduledSubmissionProfileStore(
                inner,
                Caches.<ScheduledSubmissionProfile>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledSubmissionProfile> findScheduledSubmissionProfiles(ScheduledSubmissionProfileStore store, ScheduledSubmissionProfileQuery query) {
        return query.apply(store.list());
    }
}
