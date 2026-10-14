package com.acme.finance.regreport.submission.exception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalSubmissionThresholdStores {
    private RegionalSubmissionThresholdStores() {}

    public static RegionalSubmissionThresholdStore newMemoryRegionalSubmissionThresholdStore() {
        return new MemoryRegionalSubmissionThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalSubmissionThresholdStore newCachedRegionalSubmissionThresholdStore(RegionalSubmissionThresholdStore inner, int ttl, Clock clock) {
        return new CachedRegionalSubmissionThresholdStore(
                inner,
                Caches.<RegionalSubmissionThreshold>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RegionalSubmissionThreshold> findRegionalSubmissionThresholds(RegionalSubmissionThresholdStore store, RegionalSubmissionThresholdQuery query) {
        return query.apply(store.list());
    }
}
