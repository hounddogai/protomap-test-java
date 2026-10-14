package com.acme.finance.leasing.amortization.exception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientAmortizationSummaryStores {
    private LenientAmortizationSummaryStores() {}

    public static LenientAmortizationSummaryStore newMemoryLenientAmortizationSummaryStore() {
        return new MemoryLenientAmortizationSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientAmortizationSummaryStore newCachedLenientAmortizationSummaryStore(LenientAmortizationSummaryStore inner, int ttl, Clock clock) {
        return new CachedLenientAmortizationSummaryStore(
                inner,
                Caches.<LenientAmortizationSummary>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<LenientAmortizationSummary> findLenientAmortizationSummaries(LenientAmortizationSummaryStore store, LenientAmortizationSummaryQuery query) {
        return query.apply(store.list());
    }
}
