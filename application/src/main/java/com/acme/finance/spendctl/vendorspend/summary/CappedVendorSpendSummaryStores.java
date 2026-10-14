package com.acme.finance.spendctl.vendorspend.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedVendorSpendSummaryStores {
    private CappedVendorSpendSummaryStores() {}

    public static CappedVendorSpendSummaryStore newMemoryCappedVendorSpendSummaryStore() {
        return new MemoryCappedVendorSpendSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedVendorSpendSummaryStore newCachedCappedVendorSpendSummaryStore(CappedVendorSpendSummaryStore inner, int ttl, Clock clock) {
        return new CachedCappedVendorSpendSummaryStore(
                inner,
                Caches.<CappedVendorSpendSummary>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<CappedVendorSpendSummary> findCappedVendorSpendSummaries(CappedVendorSpendSummaryStore store, CappedVendorSpendSummaryQuery query) {
        return query.apply(store.list());
    }
}
