package com.acme.finance.regreport.validation.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackValidationDraftStores {
    private FallbackValidationDraftStores() {}

    public static FallbackValidationDraftStore newMemoryFallbackValidationDraftStore() {
        return new MemoryFallbackValidationDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackValidationDraftStore newCachedFallbackValidationDraftStore(FallbackValidationDraftStore inner, int ttl, Clock clock) {
        return new CachedFallbackValidationDraftStore(
                inner,
                Caches.<FallbackValidationDraft>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<FallbackValidationDraft> findFallbackValidationDrafts(FallbackValidationDraftStore store, FallbackValidationDraftQuery query) {
        return query.apply(store.list());
    }
}
