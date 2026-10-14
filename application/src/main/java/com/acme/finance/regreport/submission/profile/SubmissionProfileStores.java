package com.acme.finance.regreport.submission.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SubmissionProfileStores {
    private SubmissionProfileStores() {}

    public static SubmissionProfileStore newMemorySubmissionProfileStore() {
        return new MemorySubmissionProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static SubmissionProfileStore newCachedSubmissionProfileStore(SubmissionProfileStore inner, int ttl, Clock clock) {
        return new CachedSubmissionProfileStore(inner, Caches.<SubmissionProfile>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<SubmissionProfile> findSubmissionProfiles(SubmissionProfileStore store, SubmissionProfileQuery query) {
        return query.apply(store.list());
    }
}
