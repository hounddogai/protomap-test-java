package com.acme.finance.leasing.amortization.amortizationoverride;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AmortizationSummaryStores {
    private AmortizationSummaryStores() {}

    public static AmortizationSummaryStore newMemoryAmortizationSummaryStore() {
        return new MemoryAmortizationSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static AmortizationSummaryStore newCachedAmortizationSummaryStore(AmortizationSummaryStore inner, int ttl, Clock clock) {
        return new CachedAmortizationSummaryStore(
                inner,
                Caches.<AmortizationSummary>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<AmortizationSummary> findAmortizationSummaries(AmortizationSummaryStore store, AmortizationSummaryQuery query) {
        return query.apply(store.list());
    }
}
