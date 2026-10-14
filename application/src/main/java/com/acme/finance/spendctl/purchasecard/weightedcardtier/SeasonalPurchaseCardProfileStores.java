package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalPurchaseCardProfileStores {
    private SeasonalPurchaseCardProfileStores() {}

    public static SeasonalPurchaseCardProfileStore newMemorySeasonalPurchaseCardProfileStore() {
        return new MemorySeasonalPurchaseCardProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalPurchaseCardProfileStore newCachedSeasonalPurchaseCardProfileStore(SeasonalPurchaseCardProfileStore inner, int ttl, Clock clock) {
        return new CachedSeasonalPurchaseCardProfileStore(
                inner,
                Caches.<SeasonalPurchaseCardProfile>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalPurchaseCardProfile> findSeasonalPurchaseCardProfiles(SeasonalPurchaseCardProfileStore store, SeasonalPurchaseCardProfileQuery query) {
        return query.apply(store.list());
    }
}
