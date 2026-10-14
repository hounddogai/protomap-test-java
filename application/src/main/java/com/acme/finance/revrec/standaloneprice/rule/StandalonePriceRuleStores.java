package com.acme.finance.revrec.standaloneprice.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StandalonePriceRuleStores {
    private StandalonePriceRuleStores() {}

    public static StandalonePriceRuleStore newMemoryStandalonePriceRuleStore() {
        return new MemoryStandalonePriceRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static StandalonePriceRuleStore newCachedStandalonePriceRuleStore(StandalonePriceRuleStore inner, int ttl, Clock clock) {
        return new CachedStandalonePriceRuleStore(inner, Caches.<StandalonePriceRule>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<StandalonePriceRule> findStandalonePriceRules(StandalonePriceRuleStore store, StandalonePriceRuleQuery query) {
        return query.apply(store.list());
    }
}
