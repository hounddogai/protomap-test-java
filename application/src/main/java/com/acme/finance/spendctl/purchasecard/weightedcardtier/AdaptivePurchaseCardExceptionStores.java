package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptivePurchaseCardExceptionStores {
    private AdaptivePurchaseCardExceptionStores() {}

    public static AdaptivePurchaseCardExceptionStore newMemoryAdaptivePurchaseCardExceptionStore() {
        return new MemoryAdaptivePurchaseCardExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptivePurchaseCardExceptionStore newCachedAdaptivePurchaseCardExceptionStore(AdaptivePurchaseCardExceptionStore inner, int ttl, Clock clock) {
        return new CachedAdaptivePurchaseCardExceptionStore(
                inner,
                Caches.<AdaptivePurchaseCardException>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<AdaptivePurchaseCardException> findAdaptivePurchaseCardExceptions(AdaptivePurchaseCardExceptionStore store, AdaptivePurchaseCardExceptionQuery query) {
        return query.apply(store.list());
    }
}
