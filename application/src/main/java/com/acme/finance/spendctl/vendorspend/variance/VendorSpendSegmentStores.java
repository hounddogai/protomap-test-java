package com.acme.finance.spendctl.vendorspend.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VendorSpendSegmentStores {
    private VendorSpendSegmentStores() {}

    public static VendorSpendSegmentStore newMemoryVendorSpendSegmentStore() {
        return new MemoryVendorSpendSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static VendorSpendSegmentStore newCachedVendorSpendSegmentStore(VendorSpendSegmentStore inner, int ttl, Clock clock) {
        return new CachedVendorSpendSegmentStore(inner, Caches.<VendorSpendSegment>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<VendorSpendSegment> findVendorSpendSegments(VendorSpendSegmentStore store, VendorSpendSegmentQuery query) {
        return query.apply(store.list());
    }
}
