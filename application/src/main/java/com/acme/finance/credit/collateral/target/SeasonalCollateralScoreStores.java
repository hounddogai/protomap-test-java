package com.acme.finance.credit.collateral.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalCollateralScoreStores {
    private SeasonalCollateralScoreStores() {}

    public static SeasonalCollateralScoreStore newMemorySeasonalCollateralScoreStore() {
        return new MemorySeasonalCollateralScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalCollateralScoreStore newCachedSeasonalCollateralScoreStore(SeasonalCollateralScoreStore inner, int ttl, Clock clock) {
        return new CachedSeasonalCollateralScoreStore(
                inner,
                Caches.<SeasonalCollateralScore>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalCollateralScore> findSeasonalCollateralScores(SeasonalCollateralScoreStore store, SeasonalCollateralScoreQuery query) {
        return query.apply(store.list());
    }
}
