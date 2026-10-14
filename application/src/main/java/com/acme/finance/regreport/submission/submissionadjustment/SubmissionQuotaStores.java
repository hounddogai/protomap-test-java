package com.acme.finance.regreport.submission.submissionadjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SubmissionQuotaStores {
    private SubmissionQuotaStores() {}

    public static SubmissionQuotaStore newMemorySubmissionQuotaStore() {
        return new MemorySubmissionQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static SubmissionQuotaStore newCachedSubmissionQuotaStore(SubmissionQuotaStore inner, int ttl, Clock clock) {
        return new CachedSubmissionQuotaStore(inner, Caches.<SubmissionQuota>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<SubmissionQuota> findSubmissionQuotas(SubmissionQuotaStore store, SubmissionQuotaQuery query) {
        return query.apply(store.list());
    }
}
