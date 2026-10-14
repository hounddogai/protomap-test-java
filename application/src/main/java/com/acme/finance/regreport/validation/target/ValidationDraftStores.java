package com.acme.finance.regreport.validation.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ValidationDraftStores {
    private ValidationDraftStores() {}

    public static ValidationDraftStore newMemoryValidationDraftStore() {
        return new MemoryValidationDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static ValidationDraftStore newCachedValidationDraftStore(ValidationDraftStore inner, int ttl, Clock clock) {
        return new CachedValidationDraftStore(inner, Caches.<ValidationDraft>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<ValidationDraft> findValidationDrafts(ValidationDraftStore store, ValidationDraftQuery query) {
        return query.apply(store.list());
    }
}
