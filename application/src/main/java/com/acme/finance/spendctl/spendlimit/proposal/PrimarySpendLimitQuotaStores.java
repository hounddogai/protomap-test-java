package com.acme.finance.spendctl.spendlimit.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimarySpendLimitQuotaStores {
    private PrimarySpendLimitQuotaStores() {}

    public static PrimarySpendLimitQuotaStore newMemoryPrimarySpendLimitQuotaStore() {
        return new MemoryPrimarySpendLimitQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimarySpendLimitQuotaStore newCachedPrimarySpendLimitQuotaStore(PrimarySpendLimitQuotaStore inner, int ttl, Clock clock) {
        return new CachedPrimarySpendLimitQuotaStore(
                inner,
                Caches.<PrimarySpendLimitQuota>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PrimarySpendLimitQuota> findPrimarySpendLimitQuotas(PrimarySpendLimitQuotaStore store, PrimarySpendLimitQuotaQuery query) {
        return query.apply(store.list());
    }
}
