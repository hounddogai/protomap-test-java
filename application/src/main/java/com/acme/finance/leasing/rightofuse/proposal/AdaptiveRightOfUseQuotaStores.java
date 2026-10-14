package com.acme.finance.leasing.rightofuse.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveRightOfUseQuotaStores {
    private AdaptiveRightOfUseQuotaStores() {}

    public static AdaptiveRightOfUseQuotaStore newMemoryAdaptiveRightOfUseQuotaStore() {
        return new MemoryAdaptiveRightOfUseQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveRightOfUseQuotaStore newCachedAdaptiveRightOfUseQuotaStore(AdaptiveRightOfUseQuotaStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveRightOfUseQuotaStore(
                inner,
                Caches.<AdaptiveRightOfUseQuota>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveRightOfUseQuota> findAdaptiveRightOfUseQuotas(AdaptiveRightOfUseQuotaStore store, AdaptiveRightOfUseQuotaQuery query) {
        return query.apply(store.list());
    }
}
