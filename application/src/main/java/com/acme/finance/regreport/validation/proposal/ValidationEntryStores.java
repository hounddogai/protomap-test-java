package com.acme.finance.regreport.validation.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ValidationEntryStores {
    private ValidationEntryStores() {}

    public static ValidationEntryStore newMemoryValidationEntryStore() {
        return new MemoryValidationEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static ValidationEntryStore newCachedValidationEntryStore(ValidationEntryStore inner, int ttl, Clock clock) {
        return new CachedValidationEntryStore(inner, Caches.<ValidationEntry>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ValidationEntry> findValidationEntries(ValidationEntryStore store, ValidationEntryQuery query) {
        return query.apply(store.list());
    }
}
