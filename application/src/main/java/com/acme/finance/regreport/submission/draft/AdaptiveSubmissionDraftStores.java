package com.acme.finance.regreport.submission.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveSubmissionDraftStores {
    private AdaptiveSubmissionDraftStores() {}

    public static AdaptiveSubmissionDraftStore newMemoryAdaptiveSubmissionDraftStore() {
        return new MemoryAdaptiveSubmissionDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveSubmissionDraftStore newCachedAdaptiveSubmissionDraftStore(AdaptiveSubmissionDraftStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveSubmissionDraftStore(
                inner,
                Caches.<AdaptiveSubmissionDraft>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveSubmissionDraft> findAdaptiveSubmissionDrafts(AdaptiveSubmissionDraftStore store, AdaptiveSubmissionDraftQuery query) {
        return query.apply(store.list());
    }
}
