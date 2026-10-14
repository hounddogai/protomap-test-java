package com.acme.finance.fpna.allocation.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientAllocationBundleStores {
    private LenientAllocationBundleStores() {}

    public static LenientAllocationBundleStore newMemoryLenientAllocationBundleStore() {
        return new MemoryLenientAllocationBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientAllocationBundleStore newCachedLenientAllocationBundleStore(LenientAllocationBundleStore inner, int ttl, Clock clock) {
        return new CachedLenientAllocationBundleStore(
                inner,
                Caches.<LenientAllocationBundle>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<LenientAllocationBundle> findLenientAllocationBundles(LenientAllocationBundleStore store, LenientAllocationBundleQuery query) {
        return query.apply(store.list());
    }
}
