package com.acme.finance.taxops.withholding.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WithholdingQuotaStores {
    private WithholdingQuotaStores() {}

    public static WithholdingQuotaStore newMemoryWithholdingQuotaStore() {
        return new MemoryWithholdingQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static WithholdingQuotaStore newCachedWithholdingQuotaStore(WithholdingQuotaStore inner, int ttl, Clock clock) {
        return new CachedWithholdingQuotaStore(inner, Caches.<WithholdingQuota>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<WithholdingQuota> findWithholdingQuotas(WithholdingQuotaStore store, WithholdingQuotaQuery query) {
        return query.apply(store.list());
    }
}
