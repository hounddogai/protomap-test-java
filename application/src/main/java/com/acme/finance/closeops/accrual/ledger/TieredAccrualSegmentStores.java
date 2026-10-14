package com.acme.finance.closeops.accrual.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredAccrualSegmentStores {
    private TieredAccrualSegmentStores() {}

    public static TieredAccrualSegmentStore newMemoryTieredAccrualSegmentStore() {
        return new MemoryTieredAccrualSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredAccrualSegmentStore newCachedTieredAccrualSegmentStore(TieredAccrualSegmentStore inner, int ttl, Clock clock) {
        return new CachedTieredAccrualSegmentStore(
                inner,
                Caches.<TieredAccrualSegment>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<TieredAccrualSegment> findTieredAccrualSegments(TieredAccrualSegmentStore store, TieredAccrualSegmentQuery query) {
        return query.apply(store.list());
    }
}
