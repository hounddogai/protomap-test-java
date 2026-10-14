package com.acme.finance.credit.creditline.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingCreditLineQuotaStores {
    private PendingCreditLineQuotaStores() {}

    public static PendingCreditLineQuotaStore newMemoryPendingCreditLineQuotaStore() {
        return new MemoryPendingCreditLineQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingCreditLineQuotaStore newCachedPendingCreditLineQuotaStore(PendingCreditLineQuotaStore inner, int ttl, Clock clock) {
        return new CachedPendingCreditLineQuotaStore(
                inner,
                Caches.<PendingCreditLineQuota>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PendingCreditLineQuota> findPendingCreditLineQuotas(PendingCreditLineQuotaStore store, PendingCreditLineQuotaQuery query) {
        return query.apply(store.list());
    }
}
