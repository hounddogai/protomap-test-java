package com.acme.finance.credit.collateral.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledCollateralScoreStores {
    private ScheduledCollateralScoreStores() {}

    public static ScheduledCollateralScoreStore newMemoryScheduledCollateralScoreStore() {
        return new MemoryScheduledCollateralScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledCollateralScoreStore newCachedScheduledCollateralScoreStore(ScheduledCollateralScoreStore inner, int ttl, Clock clock) {
        return new CachedScheduledCollateralScoreStore(
                inner,
                Caches.<ScheduledCollateralScore>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledCollateralScore> findScheduledCollateralScores(ScheduledCollateralScoreStore store, ScheduledCollateralScoreQuery query) {
        return query.apply(store.list());
    }
}
