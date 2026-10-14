package com.acme.finance.leasing.amortization.amortizationcycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AmortizationSegmentStores {
    private AmortizationSegmentStores() {}

    public static AmortizationSegmentStore newMemoryAmortizationSegmentStore() {
        return new MemoryAmortizationSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static AmortizationSegmentStore newCachedAmortizationSegmentStore(AmortizationSegmentStore inner, int ttl, Clock clock) {
        return new CachedAmortizationSegmentStore(
                inner,
                Caches.<AmortizationSegment>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<AmortizationSegment> findAmortizationSegments(AmortizationSegmentStore store, AmortizationSegmentQuery query) {
        return query.apply(store.list());
    }
}
