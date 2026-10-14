package com.acme.finance.regreport.template.templatemanifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedTemplateSegmentStores {
    private BatchedTemplateSegmentStores() {}

    public static BatchedTemplateSegmentStore newMemoryBatchedTemplateSegmentStore() {
        return new MemoryBatchedTemplateSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedTemplateSegmentStore newCachedBatchedTemplateSegmentStore(BatchedTemplateSegmentStore inner, int ttl, Clock clock) {
        return new CachedBatchedTemplateSegmentStore(
                inner,
                Caches.<BatchedTemplateSegment>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<BatchedTemplateSegment> findBatchedTemplateSegments(BatchedTemplateSegmentStore store, BatchedTemplateSegmentQuery query) {
        return query.apply(store.list());
    }
}
