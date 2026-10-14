package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackReceiptQuotaStores {
    private FallbackReceiptQuotaStores() {}

    public static FallbackReceiptQuotaStore newMemoryFallbackReceiptQuotaStore() {
        return new MemoryFallbackReceiptQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackReceiptQuotaStore newCachedFallbackReceiptQuotaStore(FallbackReceiptQuotaStore inner, int ttl, Clock clock) {
        return new CachedFallbackReceiptQuotaStore(
                inner,
                Caches.<FallbackReceiptQuota>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<FallbackReceiptQuota> findFallbackReceiptQuotas(FallbackReceiptQuotaStore store, FallbackReceiptQuotaQuery query) {
        return query.apply(store.list());
    }
}
