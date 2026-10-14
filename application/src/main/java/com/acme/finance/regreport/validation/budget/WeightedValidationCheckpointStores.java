package com.acme.finance.regreport.validation.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedValidationCheckpointStores {
    private WeightedValidationCheckpointStores() {}

    public static WeightedValidationCheckpointStore newMemoryWeightedValidationCheckpointStore() {
        return new MemoryWeightedValidationCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedValidationCheckpointStore newCachedWeightedValidationCheckpointStore(WeightedValidationCheckpointStore inner, int ttl, Clock clock) {
        return new CachedWeightedValidationCheckpointStore(
                inner,
                Caches.<WeightedValidationCheckpoint>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<WeightedValidationCheckpoint> findWeightedValidationCheckpoints(WeightedValidationCheckpointStore store, WeightedValidationCheckpointQuery query) {
        return query.apply(store.list());
    }
}
