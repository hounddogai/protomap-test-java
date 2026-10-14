package com.acme.finance.taxops.taxreturn.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxReturnSegmentStores {
    private TaxReturnSegmentStores() {}

    public static TaxReturnSegmentStore newMemoryTaxReturnSegmentStore() {
        return new MemoryTaxReturnSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxReturnSegmentStore newCachedTaxReturnSegmentStore(TaxReturnSegmentStore inner, int ttl, Clock clock) {
        return new CachedTaxReturnSegmentStore(inner, Caches.<TaxReturnSegment>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<TaxReturnSegment> findTaxReturnSegments(TaxReturnSegmentStore store, TaxReturnSegmentQuery query) {
        return query.apply(store.list());
    }
}
