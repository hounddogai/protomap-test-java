package com.acme.finance.fpna.headcountplan.planbundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyHeadcountPlanQuotaStores {
    private LegacyHeadcountPlanQuotaStores() {}

    public static LegacyHeadcountPlanQuotaStore newMemoryLegacyHeadcountPlanQuotaStore() {
        return new MemoryLegacyHeadcountPlanQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyHeadcountPlanQuotaStore newCachedLegacyHeadcountPlanQuotaStore(LegacyHeadcountPlanQuotaStore inner, int ttl, Clock clock) {
        return new CachedLegacyHeadcountPlanQuotaStore(
                inner,
                Caches.<LegacyHeadcountPlanQuota>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<LegacyHeadcountPlanQuota> findLegacyHeadcountPlanQuotas(LegacyHeadcountPlanQuotaStore store, LegacyHeadcountPlanQuotaQuery query) {
        return query.apply(store.list());
    }
}
