package com.acme.finance.leasing.rightofuse.useplan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryRightOfUseQuotaStores {
    private PrimaryRightOfUseQuotaStores() {}

    public static PrimaryRightOfUseQuotaStore newMemoryPrimaryRightOfUseQuotaStore() {
        return new MemoryPrimaryRightOfUseQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryRightOfUseQuotaStore newCachedPrimaryRightOfUseQuotaStore(PrimaryRightOfUseQuotaStore inner, int ttl, Clock clock) {
        return new CachedPrimaryRightOfUseQuotaStore(
                inner,
                Caches.<PrimaryRightOfUseQuota>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryRightOfUseQuota> findPrimaryRightOfUseQuotas(PrimaryRightOfUseQuotaStore store, PrimaryRightOfUseQuotaQuery query) {
        return query.apply(store.list());
    }
}
