package com.acme.finance.credit.rating.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedRatingOverrideStores {
    private CappedRatingOverrideStores() {}

    public static CappedRatingOverrideStore newMemoryCappedRatingOverrideStore() {
        return new MemoryCappedRatingOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedRatingOverrideStore newCachedCappedRatingOverrideStore(CappedRatingOverrideStore inner, int ttl, Clock clock) {
        return new CachedCappedRatingOverrideStore(
                inner,
                Caches.<CappedRatingOverride>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<CappedRatingOverride> findCappedRatingOverrides(CappedRatingOverrideStore store, CappedRatingOverrideQuery query) {
        return query.apply(store.list());
    }
}
