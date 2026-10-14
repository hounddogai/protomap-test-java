package com.acme.finance.regreport.validation.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ValidationCheckpointStores {
    private ValidationCheckpointStores() {}

    public static ValidationCheckpointStore newMemoryValidationCheckpointStore() {
        return new MemoryValidationCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static ValidationCheckpointStore newCachedValidationCheckpointStore(ValidationCheckpointStore inner, int ttl, Clock clock) {
        return new CachedValidationCheckpointStore(
                inner,
                Caches.<ValidationCheckpoint>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ValidationCheckpoint> findValidationCheckpoints(ValidationCheckpointStore store, ValidationCheckpointQuery query) {
        return query.apply(store.list());
    }
}
