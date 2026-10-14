package com.acme.finance.credit.rating.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientRatingRuleStores {
    private LenientRatingRuleStores() {}

    public static LenientRatingRuleStore newMemoryLenientRatingRuleStore() {
        return new MemoryLenientRatingRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientRatingRuleStore newCachedLenientRatingRuleStore(LenientRatingRuleStore inner, int ttl, Clock clock) {
        return new CachedLenientRatingRuleStore(inner, Caches.<LenientRatingRule>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<LenientRatingRule> findLenientRatingRules(LenientRatingRuleStore store, LenientRatingRuleQuery query) {
        return query.apply(store.list());
    }
}
