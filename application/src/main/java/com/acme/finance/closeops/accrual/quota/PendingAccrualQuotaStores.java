package com.acme.finance.closeops.accrual.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingAccrualQuotaStores {
    private PendingAccrualQuotaStores() {}

    public static PendingAccrualQuotaStore newMemoryPendingAccrualQuotaStore() {
        return new MemoryPendingAccrualQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingAccrualQuotaStore newCachedPendingAccrualQuotaStore(PendingAccrualQuotaStore inner, int ttl, Clock clock) {
        return new CachedPendingAccrualQuotaStore(
                inner,
                Caches.<PendingAccrualQuota>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PendingAccrualQuota> findPendingAccrualQuotas(PendingAccrualQuotaStore store, PendingAccrualQuotaQuery query) {
        return query.apply(store.list());
    }
}
