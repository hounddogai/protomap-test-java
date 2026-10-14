package com.acme.finance.spendctl.receipt.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveReceiptRequestStores {
    private AdaptiveReceiptRequestStores() {}

    public static AdaptiveReceiptRequestStore newMemoryAdaptiveReceiptRequestStore() {
        return new MemoryAdaptiveReceiptRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveReceiptRequestStore newCachedAdaptiveReceiptRequestStore(AdaptiveReceiptRequestStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveReceiptRequestStore(
                inner,
                Caches.<AdaptiveReceiptRequest>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveReceiptRequest> findAdaptiveReceiptRequests(AdaptiveReceiptRequestStore store, AdaptiveReceiptRequestQuery query) {
        return query.apply(store.list());
    }
}
