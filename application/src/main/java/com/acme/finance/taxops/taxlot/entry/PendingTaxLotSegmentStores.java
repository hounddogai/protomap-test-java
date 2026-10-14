package com.acme.finance.taxops.taxlot.entry;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingTaxLotSegmentStores {
    private PendingTaxLotSegmentStores() {}

    public static PendingTaxLotSegmentStore newMemoryPendingTaxLotSegmentStore() {
        return new MemoryPendingTaxLotSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingTaxLotSegmentStore newCachedPendingTaxLotSegmentStore(PendingTaxLotSegmentStore inner, int ttl, Clock clock) {
        return new CachedPendingTaxLotSegmentStore(
                inner,
                Caches.<PendingTaxLotSegment>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PendingTaxLotSegment> findPendingTaxLotSegments(PendingTaxLotSegmentStore store, PendingTaxLotSegmentQuery query) {
        return query.apply(store.list());
    }
}
