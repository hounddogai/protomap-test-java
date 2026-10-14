package com.acme.finance.spendctl.vendorspend.spendvariance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackVendorSpendSegmentStores {
    private FallbackVendorSpendSegmentStores() {}

    public static FallbackVendorSpendSegmentStore newMemoryFallbackVendorSpendSegmentStore() {
        return new MemoryFallbackVendorSpendSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackVendorSpendSegmentStore newCachedFallbackVendorSpendSegmentStore(FallbackVendorSpendSegmentStore inner, int ttl, Clock clock) {
        return new CachedFallbackVendorSpendSegmentStore(
                inner,
                Caches.<FallbackVendorSpendSegment>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<FallbackVendorSpendSegment> findFallbackVendorSpendSegments(FallbackVendorSpendSegmentStore store, FallbackVendorSpendSegmentQuery query) {
        return query.apply(store.list());
    }
}
