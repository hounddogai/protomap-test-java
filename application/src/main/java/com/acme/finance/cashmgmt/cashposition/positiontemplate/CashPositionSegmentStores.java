package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CashPositionSegmentStores {
    private CashPositionSegmentStores() {}

    public static CashPositionSegmentStore newMemoryCashPositionSegmentStore() {
        return new MemoryCashPositionSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static CashPositionSegmentStore newCachedCashPositionSegmentStore(CashPositionSegmentStore inner, int ttl, Clock clock) {
        return new CachedCashPositionSegmentStore(
                inner,
                Caches.<CashPositionSegment>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<CashPositionSegment> findCashPositionSegments(CashPositionSegmentStore store, CashPositionSegmentQuery query) {
        return query.apply(store.list());
    }
}
