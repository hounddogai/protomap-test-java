package com.acme.finance.spendctl.spendlimit.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultSpendLimitQuotaStores {
    private DefaultSpendLimitQuotaStores() {}

    public static DefaultSpendLimitQuotaStore newMemoryDefaultSpendLimitQuotaStore() {
        return new MemoryDefaultSpendLimitQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultSpendLimitQuotaStore newCachedDefaultSpendLimitQuotaStore(DefaultSpendLimitQuotaStore inner, int ttl, Clock clock) {
        return new CachedDefaultSpendLimitQuotaStore(
                inner,
                Caches.<DefaultSpendLimitQuota>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<DefaultSpendLimitQuota> findDefaultSpendLimitQuotas(DefaultSpendLimitQuotaStore store, DefaultSpendLimitQuotaQuery query) {
        return query.apply(store.list());
    }
}
