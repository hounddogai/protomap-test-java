package com.acme.finance.regreport.filing.manualfilingcheckpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledFilingProfileStores {
    private ScheduledFilingProfileStores() {}

    public static ScheduledFilingProfileStore newMemoryScheduledFilingProfileStore() {
        return new MemoryScheduledFilingProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledFilingProfileStore newCachedScheduledFilingProfileStore(ScheduledFilingProfileStore inner, int ttl, Clock clock) {
        return new CachedScheduledFilingProfileStore(
                inner,
                Caches.<ScheduledFilingProfile>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledFilingProfile> findScheduledFilingProfiles(ScheduledFilingProfileStore store, ScheduledFilingProfileQuery query) {
        return query.apply(store.list());
    }
}
