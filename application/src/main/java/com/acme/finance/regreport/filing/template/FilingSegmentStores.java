package com.acme.finance.regreport.filing.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingSegmentStores {
    private FilingSegmentStores() {}

    public static FilingSegmentStore newMemoryFilingSegmentStore() {
        return new MemoryFilingSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingSegmentStore newCachedFilingSegmentStore(FilingSegmentStore inner, int ttl, Clock clock) {
        return new CachedFilingSegmentStore(inner, Caches.<FilingSegment>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<FilingSegment> findFilingSegments(FilingSegmentStore store, FilingSegmentQuery query) {
        return query.apply(store.list());
    }
}
