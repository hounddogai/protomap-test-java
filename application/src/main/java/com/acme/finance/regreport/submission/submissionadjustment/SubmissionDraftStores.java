package com.acme.finance.regreport.submission.submissionadjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SubmissionDraftStores {
    private SubmissionDraftStores() {}

    public static SubmissionDraftStore newMemorySubmissionDraftStore() {
        return new MemorySubmissionDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static SubmissionDraftStore newCachedSubmissionDraftStore(SubmissionDraftStore inner, int ttl, Clock clock) {
        return new CachedSubmissionDraftStore(inner, Caches.<SubmissionDraft>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<SubmissionDraft> findSubmissionDrafts(SubmissionDraftStore store, SubmissionDraftQuery query) {
        return query.apply(store.list());
    }
}
