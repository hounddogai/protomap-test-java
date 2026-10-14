package com.acme.finance.regreport.submission.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualSubmissionExceptionStores {
    private ManualSubmissionExceptionStores() {}

    public static ManualSubmissionExceptionStore newMemoryManualSubmissionExceptionStore() {
        return new MemoryManualSubmissionExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualSubmissionExceptionStore newCachedManualSubmissionExceptionStore(ManualSubmissionExceptionStore inner, int ttl, Clock clock) {
        return new CachedManualSubmissionExceptionStore(
                inner,
                Caches.<ManualSubmissionException>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ManualSubmissionException> findManualSubmissionExceptions(ManualSubmissionExceptionStore store, ManualSubmissionExceptionQuery query) {
        return query.apply(store.list());
    }
}
