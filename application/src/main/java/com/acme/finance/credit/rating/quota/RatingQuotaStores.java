package com.acme.finance.credit.rating.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RatingQuotaStores {
    private RatingQuotaStores() {}

    public static RatingQuotaStore newMemoryRatingQuotaStore() {
        return new MemoryRatingQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static RatingQuotaStore newCachedRatingQuotaStore(RatingQuotaStore inner, int ttl, Clock clock) {
        return new CachedRatingQuotaStore(inner, Caches.<RatingQuota>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<RatingQuota> findRatingQuotas(RatingQuotaStore store, RatingQuotaQuery query) {
        return query.apply(store.list());
    }
}
