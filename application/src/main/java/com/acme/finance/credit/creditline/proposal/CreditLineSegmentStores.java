package com.acme.finance.credit.creditline.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CreditLineSegmentStores {
    private CreditLineSegmentStores() {}

    public static CreditLineSegmentStore newMemoryCreditLineSegmentStore() {
        return new MemoryCreditLineSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static CreditLineSegmentStore newCachedCreditLineSegmentStore(CreditLineSegmentStore inner, int ttl, Clock clock) {
        return new CachedCreditLineSegmentStore(inner, Caches.<CreditLineSegment>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<CreditLineSegment> findCreditLineSegments(CreditLineSegmentStore store, CreditLineSegmentQuery query) {
        return query.apply(store.list());
    }
}
