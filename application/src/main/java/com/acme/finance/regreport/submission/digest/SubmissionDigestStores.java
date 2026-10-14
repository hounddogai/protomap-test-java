package com.acme.finance.regreport.submission.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SubmissionDigestStores {
    private SubmissionDigestStores() {}

    public static SubmissionDigestStore newMemorySubmissionDigestStore() {
        return new MemorySubmissionDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static SubmissionDigestStore newCachedSubmissionDigestStore(SubmissionDigestStore inner, int ttl, Clock clock) {
        return new CachedSubmissionDigestStore(inner, Caches.<SubmissionDigest>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<SubmissionDigest> findSubmissionDigests(SubmissionDigestStore store, SubmissionDigestQuery query) {
        return query.apply(store.list());
    }
}
