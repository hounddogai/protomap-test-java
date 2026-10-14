package com.acme.finance.taxops.taxlot.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxLotSegmentStores {
    private TaxLotSegmentStores() {}

    public static TaxLotSegmentStore newMemoryTaxLotSegmentStore() {
        return new MemoryTaxLotSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxLotSegmentStore newCachedTaxLotSegmentStore(TaxLotSegmentStore inner, int ttl, Clock clock) {
        return new CachedTaxLotSegmentStore(inner, Caches.<TaxLotSegment>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<TaxLotSegment> findTaxLotSegments(TaxLotSegmentStore store, TaxLotSegmentQuery query) {
        return query.apply(store.list());
    }
}
