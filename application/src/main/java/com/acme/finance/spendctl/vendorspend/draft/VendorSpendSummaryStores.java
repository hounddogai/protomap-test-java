package com.acme.finance.spendctl.vendorspend.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VendorSpendSummaryStores {
    private VendorSpendSummaryStores() {}

    public static VendorSpendSummaryStore newMemoryVendorSpendSummaryStore() {
        return new MemoryVendorSpendSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static VendorSpendSummaryStore newCachedVendorSpendSummaryStore(VendorSpendSummaryStore inner, int ttl, Clock clock) {
        return new CachedVendorSpendSummaryStore(inner, Caches.<VendorSpendSummary>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<VendorSpendSummary> findVendorSpendSummaries(VendorSpendSummaryStore store, VendorSpendSummaryQuery query) {
        return query.apply(store.list());
    }
}
