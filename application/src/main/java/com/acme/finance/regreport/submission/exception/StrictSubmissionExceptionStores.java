package com.acme.finance.regreport.submission.exception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictSubmissionExceptionStores {
    private StrictSubmissionExceptionStores() {}

    public static StrictSubmissionExceptionStore newMemoryStrictSubmissionExceptionStore() {
        return new MemoryStrictSubmissionExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictSubmissionExceptionStore newCachedStrictSubmissionExceptionStore(StrictSubmissionExceptionStore inner, int ttl, Clock clock) {
        return new CachedStrictSubmissionExceptionStore(
                inner,
                Caches.<StrictSubmissionException>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<StrictSubmissionException> findStrictSubmissionExceptions(StrictSubmissionExceptionStore store, StrictSubmissionExceptionQuery query) {
        return query.apply(store.list());
    }
}
