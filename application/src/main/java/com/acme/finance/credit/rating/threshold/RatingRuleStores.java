package com.acme.finance.credit.rating.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RatingRuleStores {
    private RatingRuleStores() {}

    public static RatingRuleStore newMemoryRatingRuleStore() {
        return new MemoryRatingRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static RatingRuleStore newCachedRatingRuleStore(RatingRuleStore inner, int ttl, Clock clock) {
        return new CachedRatingRuleStore(inner, Caches.<RatingRule>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<RatingRule> findRatingRules(RatingRuleStore store, RatingRuleQuery query) {
        return query.apply(store.list());
    }
}
