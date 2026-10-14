package com.acme.finance.spendctl.purchasecard.cardquota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalPurchaseCardQuotaStores {
    private GlobalPurchaseCardQuotaStores() {}

    public static GlobalPurchaseCardQuotaStore newMemoryGlobalPurchaseCardQuotaStore() {
        return new MemoryGlobalPurchaseCardQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalPurchaseCardQuotaStore newCachedGlobalPurchaseCardQuotaStore(GlobalPurchaseCardQuotaStore inner, int ttl, Clock clock) {
        return new CachedGlobalPurchaseCardQuotaStore(
                inner,
                Caches.<GlobalPurchaseCardQuota>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<GlobalPurchaseCardQuota> findGlobalPurchaseCardQuotas(GlobalPurchaseCardQuotaStore store, GlobalPurchaseCardQuotaQuery query) {
        return query.apply(store.list());
    }
}
