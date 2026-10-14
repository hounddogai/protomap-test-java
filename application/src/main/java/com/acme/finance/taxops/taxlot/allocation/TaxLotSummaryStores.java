package com.acme.finance.taxops.taxlot.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxLotSummaryStores {
    private TaxLotSummaryStores() {}

    public static TaxLotSummaryStore newMemoryTaxLotSummaryStore() {
        return new MemoryTaxLotSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxLotSummaryStore newCachedTaxLotSummaryStore(TaxLotSummaryStore inner, int ttl, Clock clock) {
        return new CachedTaxLotSummaryStore(inner, Caches.<TaxLotSummary>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<TaxLotSummary> findTaxLotSummaries(TaxLotSummaryStore store, TaxLotSummaryQuery query) {
        return query.apply(store.list());
    }
}
