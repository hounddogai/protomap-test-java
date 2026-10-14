package com.acme.finance.regreport.submission.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SubmissionAgreementStores {
    private SubmissionAgreementStores() {}

    public static SubmissionAgreementStore newMemorySubmissionAgreementStore() {
        return new MemorySubmissionAgreementStore(new HashMap<>(), new ArrayList<>());
    }

    public static SubmissionAgreementStore newCachedSubmissionAgreementStore(SubmissionAgreementStore inner, int ttl, Clock clock) {
        return new CachedSubmissionAgreementStore(inner, Caches.<SubmissionAgreement>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<SubmissionAgreement> findSubmissionAgreements(SubmissionAgreementStore store, SubmissionAgreementQuery query) {
        return query.apply(store.list());
    }
}
