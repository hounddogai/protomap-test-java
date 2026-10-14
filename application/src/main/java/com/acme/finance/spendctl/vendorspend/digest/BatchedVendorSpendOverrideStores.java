package com.acme.finance.spendctl.vendorspend.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedVendorSpendOverrideStores {
    private BatchedVendorSpendOverrideStores() {}

    public static BatchedVendorSpendOverrideStore newMemoryBatchedVendorSpendOverrideStore() {
        return new MemoryBatchedVendorSpendOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedVendorSpendOverrideStore newCachedBatchedVendorSpendOverrideStore(BatchedVendorSpendOverrideStore inner, int ttl, Clock clock) {
        return new CachedBatchedVendorSpendOverrideStore(
                inner,
                Caches.<BatchedVendorSpendOverride>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<BatchedVendorSpendOverride> findBatchedVendorSpendOverrides(BatchedVendorSpendOverrideStore store, BatchedVendorSpendOverrideQuery query) {
        return query.apply(store.list());
    }
}
