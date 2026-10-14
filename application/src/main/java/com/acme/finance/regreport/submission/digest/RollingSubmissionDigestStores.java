package com.acme.finance.regreport.submission.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingSubmissionDigestStores {
    private RollingSubmissionDigestStores() {}

    public static RollingSubmissionDigestStore newMemoryRollingSubmissionDigestStore() {
        return new MemoryRollingSubmissionDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingSubmissionDigestStore newCachedRollingSubmissionDigestStore(RollingSubmissionDigestStore inner, int ttl, Clock clock) {
        return new CachedRollingSubmissionDigestStore(
                inner,
                Caches.<RollingSubmissionDigest>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RollingSubmissionDigest> findRollingSubmissionDigests(RollingSubmissionDigestStore store, RollingSubmissionDigestQuery query) {
        return query.apply(store.list());
    }
}
