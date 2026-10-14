package com.acme.finance.regreport.template.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedTemplateReservationStores {
    private BatchedTemplateReservationStores() {}

    public static BatchedTemplateReservationStore newMemoryBatchedTemplateReservationStore() {
        return new MemoryBatchedTemplateReservationStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedTemplateReservationStore newCachedBatchedTemplateReservationStore(BatchedTemplateReservationStore inner, int ttl, Clock clock) {
        return new CachedBatchedTemplateReservationStore(
                inner,
                Caches.<BatchedTemplateReservation>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<BatchedTemplateReservation> findBatchedTemplateReservations(BatchedTemplateReservationStore store, BatchedTemplateReservationQuery query) {
        return query.apply(store.list());
    }
}
