package com.acme.finance.credit.rating.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RatingAuditStores {
    private RatingAuditStores() {}

    public static RatingAuditStore newMemoryRatingAuditStore() {
        return new MemoryRatingAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static RatingAuditStore newCachedRatingAuditStore(RatingAuditStore inner, int ttl, Clock clock) {
        return new CachedRatingAuditStore(inner, Caches.<RatingAudit>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<RatingAudit> findRatingAudits(RatingAuditStore store, RatingAuditQuery query) {
        return query.apply(store.list());
    }
}
