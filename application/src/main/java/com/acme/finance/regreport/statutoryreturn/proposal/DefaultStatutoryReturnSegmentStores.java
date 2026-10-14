package com.acme.finance.regreport.statutoryreturn.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultStatutoryReturnSegmentStores {
    private DefaultStatutoryReturnSegmentStores() {}

    public static DefaultStatutoryReturnSegmentStore newMemoryDefaultStatutoryReturnSegmentStore() {
        return new MemoryDefaultStatutoryReturnSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultStatutoryReturnSegmentStore newCachedDefaultStatutoryReturnSegmentStore(DefaultStatutoryReturnSegmentStore inner, int ttl, Clock clock) {
        return new CachedDefaultStatutoryReturnSegmentStore(
                inner,
                Caches.<DefaultStatutoryReturnSegment>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<DefaultStatutoryReturnSegment> findDefaultStatutoryReturnSegments(DefaultStatutoryReturnSegmentStore store, DefaultStatutoryReturnSegmentQuery query) {
        return query.apply(store.list());
    }
}
