package com.acme.finance.regreport.submission.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SubmissionAuditStores {
    private SubmissionAuditStores() {}

    public static SubmissionAuditStore newMemorySubmissionAuditStore() {
        return new MemorySubmissionAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static SubmissionAuditStore newCachedSubmissionAuditStore(SubmissionAuditStore inner, int ttl, Clock clock) {
        return new CachedSubmissionAuditStore(inner, Caches.<SubmissionAudit>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<SubmissionAudit> findSubmissionAudits(SubmissionAuditStore store, SubmissionAuditQuery query) {
        return query.apply(store.list());
    }
}
