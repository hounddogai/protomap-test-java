package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RemeasurementDraftStores {
    private RemeasurementDraftStores() {}

    public static RemeasurementDraftStore newMemoryRemeasurementDraftStore() {
        return new MemoryRemeasurementDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static RemeasurementDraftStore newCachedRemeasurementDraftStore(RemeasurementDraftStore inner, int ttl, Clock clock) {
        return new CachedRemeasurementDraftStore(inner, Caches.<RemeasurementDraft>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<RemeasurementDraft> findRemeasurementDrafts(RemeasurementDraftStore store, RemeasurementDraftQuery query) {
        return query.apply(store.list());
    }
}
