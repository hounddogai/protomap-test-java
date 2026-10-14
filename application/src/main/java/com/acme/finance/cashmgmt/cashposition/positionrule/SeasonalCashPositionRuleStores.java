package com.acme.finance.cashmgmt.cashposition.positionrule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalCashPositionRuleStores {
    private SeasonalCashPositionRuleStores() {}

    public static SeasonalCashPositionRuleStore newMemorySeasonalCashPositionRuleStore() {
        return new MemorySeasonalCashPositionRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalCashPositionRuleStore newCachedSeasonalCashPositionRuleStore(SeasonalCashPositionRuleStore inner, int ttl, Clock clock) {
        return new CachedSeasonalCashPositionRuleStore(
                inner,
                Caches.<SeasonalCashPositionRule>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalCashPositionRule> findSeasonalCashPositionRules(SeasonalCashPositionRuleStore store, SeasonalCashPositionRuleQuery query) {
        return query.apply(store.list());
    }
}
