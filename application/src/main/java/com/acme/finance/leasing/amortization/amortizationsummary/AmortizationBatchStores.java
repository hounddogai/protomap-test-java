package com.acme.finance.leasing.amortization.amortizationsummary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AmortizationBatchStores {
    private AmortizationBatchStores() {}

    public static AmortizationBatchStore newMemoryAmortizationBatchStore() {
        return new MemoryAmortizationBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static AmortizationBatchStore newCachedAmortizationBatchStore(AmortizationBatchStore inner, int ttl, Clock clock) {
        return new CachedAmortizationBatchStore(inner, Caches.<AmortizationBatch>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<AmortizationBatch> findAmortizationBatches(AmortizationBatchStore store, AmortizationBatchQuery query) {
        return query.apply(store.list());
    }
}
