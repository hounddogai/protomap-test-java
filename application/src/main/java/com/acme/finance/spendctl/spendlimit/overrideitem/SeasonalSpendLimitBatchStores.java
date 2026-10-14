package com.acme.finance.spendctl.spendlimit.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalSpendLimitBatchStores {
    private SeasonalSpendLimitBatchStores() {}

    public static SeasonalSpendLimitBatchStore newMemorySeasonalSpendLimitBatchStore() {
        return new MemorySeasonalSpendLimitBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalSpendLimitBatchStore newCachedSeasonalSpendLimitBatchStore(SeasonalSpendLimitBatchStore inner, int ttl, Clock clock) {
        return new CachedSeasonalSpendLimitBatchStore(
                inner,
                Caches.<SeasonalSpendLimitBatch>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalSpendLimitBatch> findSeasonalSpendLimitBatches(SeasonalSpendLimitBatchStore store, SeasonalSpendLimitBatchQuery query) {
        return query.apply(store.list());
    }
}
