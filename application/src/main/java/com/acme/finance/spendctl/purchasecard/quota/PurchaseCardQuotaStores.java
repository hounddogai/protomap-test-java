package com.acme.finance.spendctl.purchasecard.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PurchaseCardQuotaStores {
    private PurchaseCardQuotaStores() {}

    public static PurchaseCardQuotaStore newMemoryPurchaseCardQuotaStore() {
        return new MemoryPurchaseCardQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static PurchaseCardQuotaStore newCachedPurchaseCardQuotaStore(PurchaseCardQuotaStore inner, int ttl, Clock clock) {
        return new CachedPurchaseCardQuotaStore(inner, Caches.<PurchaseCardQuota>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<PurchaseCardQuota> findPurchaseCardQuotas(PurchaseCardQuotaStore store, PurchaseCardQuotaQuery query) {
        return query.apply(store.list());
    }
}
